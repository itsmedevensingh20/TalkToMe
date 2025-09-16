package org.talktome

import androidx.core.util.TimeUtils

actual fun getEpochTime(): Long {
    return System.currentTimeMillis() / 1000
}