package com.v2ray.ang.core

import com.v2ray.ang.AppConfig

/**
 * Picks the server name a MASQUE handshake presents.
 *
 * The default this app ships is `www.aparat.ir`; the names it or its upstream shipped before are treated as
 * "unset", so a profile that kept one follows the current default. Any other name a profile or the settings
 * store keeps is used as it is.
 */
object AetherMasqueSni {

    /** The name every MASQUE handshake sends unless a profile or the settings name another. */
    const val DEFAULT = AppConfig.AETHER_MASQUE_SNI

    /**
     * The defaults this app shipped before: `www.cloudflare.com`, whose name Cloudflare blocked for MASQUE over
     * HTTP/2 on IPv4, then `chatgpt.com`, and `www.chess.com` from PattNG.
     */
    private val RETIRED = setOf("www.cloudflare.com", "chatgpt.com", "www.chess.com")

    /** The name to send, given what a profile or the settings stored; blank and a retired default fall back. */
    fun resolve(stored: String?): String {
        val name = stored?.trim().orEmpty()
        if (name.isEmpty() || name.lowercase() in RETIRED) return DEFAULT
        return name
    }

    /** [stored] with a retired default replaced by the current one; blank stays blank, for the caller's own rule. */
    fun migrated(stored: String): String = if (stored.lowercase() in RETIRED) DEFAULT else stored
}
