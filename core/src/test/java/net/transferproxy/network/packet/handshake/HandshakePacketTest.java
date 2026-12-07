/*
 * MIT License
 *
 * Copyright (c) 2026 Yvan Mazy
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package net.transferproxy.network.packet.handshake;

import net.transferproxy.api.network.connection.ConnectionState;
import net.transferproxy.api.network.connection.PlayerConnection;
import net.transferproxy.api.util.test.MockedTransferProxy;
import net.transferproxy.network.packet.PacketTestBase;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class HandshakePacketTest extends PacketTestBase {

    @Test
    void testWriteReadConsistency() {
        this.testOnlyBuffer(new HandshakePacket(-1, "localhost", 25565, ConnectionState.LOGIN), HandshakePacket::new);
    }

    @Test
    void testWriteReadWithTooLongHostname() {
        this.testFailOnlyBuffer(new HandshakePacket(-1, "a".repeat(256), 25565, ConnectionState.LOGIN), HandshakePacket::new);
    }

    @Test
    void testKickBelowTransferMinimumWithAutoProtocol() {
        MockedTransferProxy.mock();
        final PlayerConnection connection = mock(PlayerConnection.class);
        // 765 = 1.20.4, which has no transfer packet. The default configuration has protocol -1 (auto)
        new HandshakePacket(765, "localhost", 25565, ConnectionState.LOGIN).handle(connection);
        verify(connection).sendPacketAndClose(any());
        verify(connection).setState(ConnectionState.CLOSED);
    }

}
