package org.talktome

actual fun getEpochTime(): Long {
    return System.currentTimeMillis() / 1000
}