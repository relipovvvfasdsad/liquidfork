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

import net.ccbluex.liquidbounce.utils.client.ClientProtocolVersion;

/**
 * Compatibility layer for ViaFabricPlus.
 *
 * ViaFabricPlus is disabled in this build, so these methods intentionally return neutral values.
 */
public enum VfpCompatibility {

    INSTANCE;

    public ClientProtocolVersion unsafeGetProtocolVersion() {
        return null;
    }

    public ClientProtocolVersion[] unsafeGetProtocolVersions() {
        return new ClientProtocolVersion[0];
    }

    public void unsafeOpenVfpProtocolSelection() {
    }

    public void unsafeSelectProtocolVersion(int protocolId) {
    }

    public boolean isEqual1_8() {
        return false;
    }

    public boolean isOlderThanOrEqual1_8() {
        return false;
    }

    public boolean isOlderThanOrEqual1_7_10() {
        return false;
    }

    public boolean isNewerThanOrEqual1_16() {
        return false;
    }

    public boolean isOlderThanOrEqual1_11_1() {
        return false;
    }
}
