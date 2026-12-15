package io.github.ouy09103.dsh_go_root.remote

import org.junit.Assert.*
import org.junit.Test

class RemoteWakeLockPolicyTest {
    @Test fun idleBackgroundConnectionDoesNotHoldWakeLock() {
        assertFalse(
            remoteBackgroundNeedsWakeLock(
                backgroundActive = true,
                remoteWorkActive = false,
                audioEnabled = false,
                locationEnabled = false,
            ),
        )
    }

    @Test fun activeWorkOrExplicitProtectionHoldsWakeLockInBackground() {
        assertTrue(
            remoteBackgroundNeedsWakeLock(
                backgroundActive = true,
                remoteWorkActive = true,
                audioEnabled = false,
                locationEnabled = false,
            ),
        )
        assertTrue(
            remoteBackgroundNeedsWakeLock(
                backgroundActive = true,
                remoteWorkActive = false,
                audioEnabled = true,
                locationEnabled = false,
            ),
        )
        assertTrue(
            remoteBackgroundNeedsWakeLock(
                backgroundActive = true,
                remoteWorkActive = false,
                audioEnabled = false,
                locationEnabled = true,
            ),
        )
    }

    @Test fun foregroundNeverHoldsRemoteWakeLock() {
        assertFalse(
            remoteBackgroundNeedsWakeLock(
                backgroundActive = false,
                remoteWorkActive = true,
                audioEnabled = true,
                locationEnabled = true,
            ),
        )
    }
}
