package com.serilum.nohostilesaroundcampfire;

import com.natamus.collective.data.BlockEntityData;
import com.natamus.collective.features.PlayerPlacedBlocksFeature;
import com.natamus.collective.functions.CampfireFunctions;
import com.natamus.collective.globalcallbacks.CachedBlockEntityCallback;
import com.natamus.collective.globalcallbacks.CollectiveSpawnCallback;
import com.serilum.nohostilesaroundcampfire.config.ConfigHandler;
import com.serilum.nohostilesaroundcampfire.events.CampfireEvent;

public class ModCommon {

	public static void init() {
		ConfigHandler.initConfig();
		load();
	}

	private static void load() {
		BlockEntityData.addCampfiresToCache();
		PlayerPlacedBlocksFeature.trackBlocksMatching(CampfireFunctions::isCampfire);

		CachedBlockEntityCallback.BLOCK_ENTITY_REMOVED.register((level, blockEntity, blockEntityType) -> {
			CampfireEvent.onCampfireRemoved(level, blockEntity, blockEntityType);
		});

		CollectiveSpawnCallback.ON_MOB_CHECK_SPAWN.register((mob, level, spawnerPos, spawnReason) -> {
			return CampfireEvent.onEntityCheckSpawn(mob, level, spawnerPos, spawnReason);
		});
	}
}