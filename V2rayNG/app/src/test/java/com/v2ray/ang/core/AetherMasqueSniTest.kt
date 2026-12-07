package com.v2ray.ang.core

import com.v2ray.ang.AppConfig
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class AetherMasqueSniTest {

    @Test
    fun theDefaultIsTheNameThatStillAnswersOverHttp2OnIpv4() {
        assertEquals("chatgpt.com", AppConfig.AETHER_MASQUE_SNI)
        assertEquals("www.cloudflare.com", AetherMasqueSni.RETIRED_DEFAULT)
    }

    @Test
    fun theRetiredDefaultAndBlankFollowTheDefault() {
        for (stored in listOf(null, "", "   ", "www.cloudflare.com", " WWW.Cloudflare.com ", "\twww.cloudflare.com\n")) {
            assertEquals(AppConfig.AETHER_MASQUE_SNI, AetherMasqueSni.resolve(stored), stored)
        }
    }

    @Test
    fun anyOtherNameIsKeptTrimmed() {
        assertEquals("chatgpt.com", AetherMasqueSni.resolve(" chatgpt.com "))
        assertEquals("consumer-masque.cloudflareclient.com", AetherMasqueSni.resolve("consumer-masque.cloudflareclient.com"))
        assertEquals("crypto.cloudflare.com", AetherMasqueSni.resolve(" crypto.cloudflare.com "))
    }
}
