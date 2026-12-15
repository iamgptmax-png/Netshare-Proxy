package com.netshare.everyproxy

data class ProxyConfig(
    val bindHost: String = "0.0.0.0",
    val httpEnabled: Boolean = true,
    val httpPort: Int = 8080,
    val socksEnabled: Boolean = true,
    val socksPort: Int = 1080,
    val authEnabled: Boolean = false,
    val username: String = "",
    val password: String = "",
    val adBlockEnabled: Boolean = true,
    val blockSocial: Boolean = false,
    val blockVideo: Boolean = false,
    val privateMode: Boolean = false,
    val dohEnabled: Boolean = false,
    val autoStartBoot: Boolean = false,
    val customBlockedDomains: String = ""
)
