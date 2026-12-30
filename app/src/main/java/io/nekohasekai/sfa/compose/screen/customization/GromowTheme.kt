package io.nekohasekai.sfa.compose.screen.customization

/**
 * Настройки внешнего вида GROMOW VPN.
 * Все цвета хранятся в формате ARGB.
 */
data class GromowTheme(
    val name: String,
    val backgroundColor: Long,
    val surfaceColor: Long,
    val primaryColor: Long,
    val secondaryColor: Long,
    val textColor: Long,
    val mutedTextColor: Long,
    val accentColor: Long,
    val backgroundImage: String? = null,
    val backgroundOpacity: Float = 1f,
    val cardOpacity: Float = 0.88f,
    val cornerRadius: Float = 24f,
    val blurEnabled: Boolean = true,
    val animationsEnabled: Boolean = true,
    val neonEffectsEnabled: Boolean = false
) {
    companion object {
        val Default = GromowTheme(
            name = "GROMOW Dark",
            backgroundColor = 0xFF090B12,
            surfaceColor = 0xFF171B29,
            primaryColor = 0xFF7C4DFF,
            secondaryColor = 0xFF242A3B,
            textColor = 0xFFFFFFFF,
            mutedTextColor = 0xFF9AA3B8,
            accentColor = 0xFF00D9FF
        )

        val Midnight = GromowTheme(
            name = "Midnight",
            backgroundColor = 0xFF050510,
            surfaceColor = 0xFF111126,
            primaryColor = 0xFF536DFE,
            secondaryColor = 0xFF1B1B38,
            textColor = 0xFFFFFFFF,
            mutedTextColor = 0xFF9292B8,
            accentColor = 0xFF00E5FF,
            neonEffectsEnabled = true
        )

        val Crimson = GromowTheme(
            name = "Crimson",
            backgroundColor = 0xFF100609,
            surfaceColor = 0xFF251018,
            primaryColor = 0xFFFF1744,
            secondaryColor = 0xFF381622,
            textColor = 0xFFFFFFFF,
            mutedTextColor = 0xFFC49AA6,
            accentColor = 0xFFFF5252,
            neonEffectsEnabled = true
        )

        val Emerald = GromowTheme(
            name = "Emerald",
            backgroundColor = 0xFF06110E,
            surfaceColor = 0xFF10251D,
            primaryColor = 0xFF00C853,
            secondaryColor = 0xFF19382B,
            textColor = 0xFFFFFFFF,
            mutedTextColor = 0xFF91B5A2,
            accentColor = 0xFF64FFDA
        )

        val Light = GromowTheme(
            name = "Light",
            backgroundColor = 0xFFF2F3F8,
            surfaceColor = 0xFFFFFFFF,
            primaryColor = 0xFF6545D8,
            secondaryColor = 0xFFE7E8F0,
            textColor = 0xFF171725,
            mutedTextColor = 0xFF77798A,
            accentColor = 0xFF008CFF,
            blurEnabled = false,
            neonEffectsEnabled = false
        )

        val presets = listOf(
            Default,
            Midnight,
            Crimson,
            Emerald,
            Light
        )
    }
}

/**
 * Типы элементов, которые можно разместить на главном экране.
 */
enum class GromowWidgetType {
    CONNECTION_BUTTON,
    CONNECTION_STATUS,
    SERVER_INFO,
    DOWNLOAD_SPEED,
    UPLOAD_SPEED,
    PING,
    TRAFFIC_GRAPH,
    SERVER_LIST,
    APP_LOGO,
    CUSTOM_TEXT,
    SPACER
}

/**
 * Положение и размер элемента на главном экране.
 * Координаты и размеры задаются в условных единицах.
 */
data class GromowWidget(
    val id: String,
    val type: GromowWidgetType,
    val x: Float = 0f,
    val y: Float = 0f,
    val width: Float = 1f,
    val height: Float = 1f,
    val visible: Boolean = true,
    val locked: Boolean = false,
    val customText: String = ""
)

/**
 * Пользовательская раскладка главного экрана.
 */
data class GromowLayout(
    val widgets: List<GromowWidget> = listOf(
        GromowWidget(
            id = "connection",
            type = GromowWidgetType.CONNECTION_BUTTON,
            x = 0.5f,
            y = 0.42f,
            width = 0.8f,
            height = 0.25f
        ),
        GromowWidget(
            id = "status",
            type = GromowWidgetType.CONNECTION_STATUS,
            x = 0.5f,
            y = 0.18f,
            width = 0.8f,
            height = 0.08f
        ),
        GromowWidget(
            id = "server",
            type = GromowWidgetType.SERVER_INFO,
            x = 0.5f,
            y = 0.72f,
            width = 0.9f,
            height = 0.12f
        )
    )
)
