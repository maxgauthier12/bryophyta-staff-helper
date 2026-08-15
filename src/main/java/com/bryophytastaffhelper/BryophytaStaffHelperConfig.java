package com.bryophytastaffhelper;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.Range;

@ConfigGroup(BryophytaStaffHelperConfig.GROUP)
public interface BryophytaStaffHelperConfig extends Config
{
	String GROUP = "bryophytastaffhelper";

	@ConfigItem(
		keyName = "lowChargeWarning",
		name = "Low charge warning",
		description = "Send a notification when the checked charge count is at or below this value."
	)
	@Range(max = 1_000)
	default int lowChargeWarning()
	{
		return 100;
	}

	@ConfigItem(
		keyName = "showInfobox",
		name = "Show charge infobox",
		description = "Show the last checked staff charge count in an infobox."
	)
	default boolean showInfobox()
	{
		return true;
	}

	@ConfigItem(
		keyName = "notifyUncharged",
		name = "Warn when uncharged",
		description = "Notify when an uncharged Bryophyta's staff is equipped."
	)
	default boolean notifyUncharged()
	{
		return true;
	}
}
