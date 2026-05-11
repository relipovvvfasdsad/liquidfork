/*
 * This file is part of LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
 *
 * Copyright (c) 2015 - 2025 CCBlueX
 *
 * LiquidBounce is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LiquidBounce is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LiquidBounce. If not, see <https://www.gnu.org/licenses/>.
 */
package net.ccbluex.liquidbounce.utils.client.vfp;

import net.minecraft.util.math.BlockPos;

/**
 * Compatibility layer for ViaFabricPlus on protocol 1.8.
 *
 * ViaFabricPlus is disabled in this build, so packet sending is unavailable.
 */
public enum VfpCompatibility1_8 {

    INSTANCE;

    public void sendSignUpdate(final BlockPos blockPos, final String[] lines) throws IllegalArgumentException {
        if (lines.length != 4) {
            throw new IllegalArgumentException("Lines length does not match 4");
        }

        throw new IllegalStateException("ViaFabricPlus is not available");
    }

    public void sendPlayerInput(Float sideways, Float forwards, boolean jumping, boolean sneaking) {
        throw new IllegalStateException("ViaFabricPlus is not available");
    }
}
