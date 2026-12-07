package com.v2ray.ang.core

import com.v2ray.ang.AppConfig

/**
 * Picks the server name a MASQUE handshake presents.
 *
 * Cloudflare began blocking the `www.cloudflare.com` server name of MASQUE over HTTP/2 on IPv4 (IPv6 still answers
 * every name), so that retired default is treated as "unset" and replaced with the current one; any other name a
 * profile or the settings store keeps is used as it is.
 */
object AetherMasqueSni {

    /** The name every MASQUE handshake sends unless a profile or the settings name another. */
    const val DEFAULT = AppConfig.AETHER_MASQUE_SNI

    /** The default this app shipped before the block, which IPv4 no longer accepts over HTTP/2. */
    const val RETIRED_DEFAULT = "www.cloudflare.com"

    /** The name to send, given what a profile or the settings stored; blank and the retired default fall back. */
    fun resolve(stored: String?): String {
        val name = stored?.trim().orEmpty()
        if (name.isEmpty() || name.equals(RETIRED_DEFAULT, ignoreCase = true)) return DEFAULT
        return name
    }
}
