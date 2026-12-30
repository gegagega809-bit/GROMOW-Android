
package io.nekohasekai.sfa.compose.screen.customization

import io.nekohasekai.sfa.database.Settings

/**
 * Сохранение выбранной темы GROMOW VPN.
 */
object GromowThemeStorage {

    private const val KEY_SELECTED_THEME = "gromow_selected_theme"

    var selectedThemeName: String
        get() = Settings.dataStore.getString(KEY_SELECTED_THEME)
            ?: GromowTheme.Default.name
        private set(value) {
            Settings.dataStore.putString(KEY_SELECTED_THEME, value)
        }

    fun getSelectedTheme(): GromowTheme {
        return GromowTheme.presets.firstOrNull {
            it.name == selectedThemeName
        } ?: GromowTheme.Default
    }

    fun selectTheme(theme: GromowTheme) {
        selectedThemeName = theme.name
    }

    fun resetTheme() {
        selectedThemeName = GromowTheme.Default.name
    }
}
