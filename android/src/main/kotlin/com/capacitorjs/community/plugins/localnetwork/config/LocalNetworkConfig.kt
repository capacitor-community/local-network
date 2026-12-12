package com.capacitorjs.community.plugins.localnetwork.config

import android.content.Context
import com.getcapacitor.Plugin

/**
 * Plugin configuration holder for the LocalNetwork plugin.
 *
 * This class is responsible for reading and parsing static configuration values
 * defined under the `plugins.LocalNetwork` key in `capacitor.config.ts`.
 *
 * Architectural rules:
 * - Read once during plugin initialization in the load() phase.
 * - Configuration values are read-only at runtime.
 * - Consumed only by native code.
 */
class LocalNetworkConfig(
    plugin: Plugin,
) {
    // ---------------------------------------------------------------------------
    // Properties
    // ---------------------------------------------------------------------------

    /**
     * Android application context.
     * Accessible for native implementation components that require system services.
     */
    val context: Context = plugin.context

    /**
     * Enables verbose native logging via LocalNetworkLogger.
     *
     * When true, additional debug information and lifecycle events are printed to Logcat.
     * Default: false
     */
    val verboseLogging: Boolean

    // ---------------------------------------------------------------------------
    // Initialization
    // ---------------------------------------------------------------------------

    init {
        // Typed accessor from Capacitor's PluginConfig. A missing key, or a value
        // of the wrong type, falls back to the default instead of throwing.
        verboseLogging = plugin.config.getBoolean(KEY_VERBOSE_LOGGING, DEFAULT_VERBOSE_LOGGING)
    }

    private companion object {
        private const val KEY_VERBOSE_LOGGING = "verboseLogging"
        private const val DEFAULT_VERBOSE_LOGGING = false
    }
}
