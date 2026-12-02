package dev.celestiacraft.railway_automation.compat;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

import dev.celestiacraft.railway_automation.compat.railways.RailwaysCompat;
import net.neoforged.fml.ModList;

public class RACompat {
	private static final Map<String, Boolean> LOADED = new ConcurrentHashMap<>();

	// 按 modid 检测并缓存，避免在渲染等热路径反复查询模块列表
	public static boolean isModLoaded(String modId) {
		return LOADED.computeIfAbsent(modId, id -> ModList.get().isLoaded(id));
	}

	// SnR 是当前唯一的运行期可选兼容，其余 mod 判定统一走 isModLoaded
	public static boolean isRailwaysLoaded() {
		return isModLoaded(RailwaysCompat.MOD_ID);
	}
}
