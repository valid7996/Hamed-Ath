package com.v2ray.ang.core

import com.v2ray.ang.AppConfig
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class AetherMasqueSniTest {

    @Test
    fun theDefaultIsTheNameThisAppShips() {
        assertEquals("www.aparat.ir", AppConfig.AETHER_MASQUE_SNI)
    }

    @Test
    fun theRetiredDefaultsAndBlankFollowTheDefault() {
        for (stored in listOf(
            null,
            "",
            "   ",
            "www.cloudflare.com",
            " WWW.Cloudflare.com ",
            "\twww.cloudflare.com\n",
            "chatgpt.com",
            " CHATGPT.com ",
            "www.chess.com",
            " www.Chess.com ",
        )) {
            assertEquals(AppConfig.AETHER_MASQUE_SNI, AetherMasqueSni.resolve(stored), stored)
        }
    }

    @Test
    fun anyOtherNameIsKeptTrimmed() {
        assertEquals("consumer-masque.cloudflareclient.com", AetherMasqueSni.resolve("consumer-masque.cloudflareclient.com"))
        assertEquals("crypto.cloudflare.com", AetherMasqueSni.resolve(" crypto.cloudflare.com "))
    }

    @Test
    fun aRetiredNameIsMigratedAndAnyOtherKept() {
        assertEquals(AppConfig.AETHER_MASQUE_SNI, AetherMasqueSni.migrated("chatgpt.com"))
        assertEquals(AppConfig.AETHER_MASQUE_SNI, AetherMasqueSni.migrated("www.chess.com"))
        assertEquals("crypto.cloudflare.com", AetherMasqueSni.migrated("crypto.cloudflare.com"))
    }
}
