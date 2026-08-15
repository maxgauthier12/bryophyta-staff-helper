package com.bryophytastaffhelper;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import net.runelite.api.ChatMessageType;
import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;
import org.junit.Test;

public class BryophytaStaffHelperPluginTest
{
	@Test
	public void parsesChargeMessageFromGameChat()
	{
		assertEquals(Integer.valueOf(42), BryophytaStaffHelperPlugin.parseChargeCount("The nature staff has 42 charges."));
		assertEquals(Integer.valueOf(999), BryophytaStaffHelperPlugin.parseChargeCount("Your Bryophyta's staff has 999 charges."));
	}

	@Test
	public void parsesChargeMessageFromAnyChatType()
	{
		assertEquals(Integer.valueOf(42), BryophytaStaffHelperPlugin.parseChargeCount("The nature staff has 42 charges."));
		assertEquals(Integer.valueOf(7), BryophytaStaffHelperPlugin.parseChargeCount("Your Bryophyta's staff has 7 charges remaining."));
	}

	@Test
	public void keepsLowChargeWarningFromLooping()
	{
		assertEquals(Integer.valueOf(5), BryophytaStaffHelperPlugin.decrementCharge(6));
		assertEquals(Integer.valueOf(0), BryophytaStaffHelperPlugin.decrementCharge(0));
	}

	@Test
	public void savedRuneCountsWithoutReducingCharges()
	{
		assertEquals(5, BryophytaStaffHelperPlugin.incrementSavedRunes(4));
	}

	@Test
	public void ignoresStaleChargeCheckImmediatelyAfterNatureRuneCast()
	{
		assertTrue(BryophytaStaffHelperPlugin.shouldIgnoreChargeMessage(Integer.valueOf(2), true, 2));
		assertTrue(!BryophytaStaffHelperPlugin.shouldIgnoreChargeMessage(Integer.valueOf(3), true, 2));
	}

	@Test
	public void natureRuneSpellCostMatchesRuneUsage()
	{
		assertEquals(2, BryophytaStaffHelperPlugin.getNatureRuneCost("Bones to Bananas"));
		assertEquals(2, BryophytaStaffHelperPlugin.getNatureRuneCost("Bind"));
		assertEquals(1, BryophytaStaffHelperPlugin.getNatureRuneCost("Superheat Item"));
		assertEquals(4, BryophytaStaffHelperPlugin.getNatureRuneCost("Energy Transfer"));
		assertEquals(0, BryophytaStaffHelperPlugin.getNatureRuneCost("Fire Blast"));
	}

	@Test
	public void natureRuneSpellWhitelistMatchesRealSpellNames()
	{
		assertTrue(BryophytaStaffHelperPlugin.isNatureRuneSpell("Bones to Bananas"));
		assertTrue(BryophytaStaffHelperPlugin.isNatureRuneSpell("Bind"));
		assertTrue(BryophytaStaffHelperPlugin.isNatureRuneSpell("Low Level Alchemy"));
		assertTrue(BryophytaStaffHelperPlugin.isNatureRuneSpell("Enchant Crossbow Bolt (Emerald)"));
		assertTrue(BryophytaStaffHelperPlugin.isNatureRuneSpell("Superheat Item"));
		assertTrue(BryophytaStaffHelperPlugin.isNatureRuneSpell("Geomancy"));
		assertTrue(BryophytaStaffHelperPlugin.isNatureRuneSpell("Entangle"));
		assertTrue(BryophytaStaffHelperPlugin.isNatureRuneSpell("Energy Transfer"));
		assertTrue(!BryophytaStaffHelperPlugin.isNatureRuneSpell("Fire Blast"));
	}

	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(BryophytaStaffHelperPlugin.class);
		RuneLite.main(args);
	}
}
