package com.serilum.nohostilesaroundcampfire.mixin;

import com.serilum.nohostilesaroundcampfire.events.CampfireEvent;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.context.UseOnContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = FlintAndSteelItem.class, priority = 1001)
public class FlintAndSteelItemMixin {
	@Inject(method = "useOn(Lnet/minecraft/world/item/context/UseOnContext;)Lnet/minecraft/world/InteractionResult;", at = @At(value = "HEAD"))
	private void useOn(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
		CampfireEvent.onCampfireLighting(context.getLevel(), context.getClickedPos(), context.getPlayer());
	}
}
