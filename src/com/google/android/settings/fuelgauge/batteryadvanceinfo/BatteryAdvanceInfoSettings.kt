/*
 * SPDX-License-Identifier: Apache-2.0
 */

package com.google.android.settings.fuelgauge.batteryadvanceinfo

import android.app.settings.SettingsEnums
import android.os.Bundle
import androidx.preference.Preference
import com.android.settings.dashboard.DashboardFragment
import com.android.settings.search.BaseSearchIndexProvider
import com.android.settingslib.search.SearchIndexable
import com.google.android.settings.R
import com.google.android.settings.update.deviceName

/** Settings page that turns battery usage summaries on or off. */
@SearchIndexable
class BatteryAdvanceInfoSettings : DashboardFragment() {

    override fun getMetricsCategory(): Int = SettingsEnums.BATTERY_ADVANCED_INFO_SETTINGS

    override fun getPreferenceScreenResId(): Int = R.xml.battery_advance_info_settings

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        super.onCreatePreferences(savedInstanceState, rootKey)
        findPreference<Preference>(KEY_FOOTER)?.title =
            getString(R.string.battery_advance_info_settings_footer, deviceName)
    }

    override fun getLogTag(): String = TAG

    companion object {
        private const val TAG = "BatteryAdvanceInfoSettings"
        private const val KEY_FOOTER = "battery_advance_info_footer"

        @JvmField
        val SEARCH_INDEX_DATA_PROVIDER =
            BaseSearchIndexProvider(R.xml.battery_advance_info_settings)
    }
}
