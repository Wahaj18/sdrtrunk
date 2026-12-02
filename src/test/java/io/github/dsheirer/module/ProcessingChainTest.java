/*
 * *****************************************************************************
 * Copyright (C) 2014-2026 Dennis Sheirer
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 * ****************************************************************************
 */

package io.github.dsheirer.module;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import io.github.dsheirer.alias.AliasModel;
import io.github.dsheirer.controller.channel.Channel;
import io.github.dsheirer.module.decode.event.DecodeEventHistory;
import java.util.Iterator;
import org.junit.jupiter.api.Test;

public class ProcessingChainTest
{
    /**
     * The module list can still be iterated after a module is added (#2794).
     */
    @Test
    void module_list_can_be_iterated_while_modules_change()
    {
        ProcessingChain processingChain = new ProcessingChain(new Channel("Test"), new AliasModel());
        Iterator<Module> modules = processingChain.getModules().iterator();
        modules.next();
        processingChain.addModule(new DecodeEventHistory(10));
        assertDoesNotThrow(() -> modules.forEachRemaining(module -> {}));
    }
}
