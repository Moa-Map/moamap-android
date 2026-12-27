package com.moamap.app.core.designsystem.token

import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * 팔레트 원색. 값은 design-system 저장소 v3.0.0 `tokens/primitive/color.json`.
 * 화면에서 직접 쓰지 않고 [MoaMapColors] 를 거친다.
 */
internal object MoaMapPrimitiveColors {
    val Black = Color(0xFF000000)
    val White = Color(0xFFFFFFFF)

    /** 흰색 40%. */
    val White40 = Color(0x66FFFFFF)

    // 무채색 램프. 토큰 이름이 primary 라 그대로 따른다(파랑 아님).
    val Primary950 = Color(0xFF0C0D0D)
    val Primary900 = Color(0xFF181A1B)
    val Primary850 = Color(0xFF242628)
    val Primary800 = Color(0xFF303336)
    val Primary750 = Color(0xFF3D4043)
    val Primary700 = Color(0xFF494D50)
    val Primary650 = Color(0xFF55595E)
    val Primary550 = Color(0xFF6D7378)
    val Primary450 = Color(0xFF878C92)
    val Primary350 = Color(0xFFA1A6AA)
    val Primary250 = Color(0xFFBCBFC2)
    val Primary150 = Color(0xFFD7D9DB)
    val Primary100 = Color(0xFFE4E5E7)
    val Primary50 = Color(0xFFF2F2F3)

    val CoralPink = Color(0xFFFFDAD7)
    val IceBlue = Color(0xFFD5F6F5)
    val Lemon = Color(0xFFFFF5C4)
    val MistBlue = Color(0xFFDCEBFF)
    val Lavender = Color(0xFFEDDEFA)
    val Peach = Color(0xFFFFE3CA)
    val Lime = Color(0xFFEFF7BE)
    val Mint = Color(0xFFD6F3DF)

    val BackgroundPrimary = Color(0xFFF7F7F7)
    val BackgroundSecondary = Color(0xFFEBEDF0)

    /** 검정 20%. */
    val BackgroundDim = Color(0x33000000)

    val StatusError = Color(0xFFF33326)
    val StatusCaution = Color(0xFFFA9538)
    val StatusSuccess = Color(0xFF3DC061)
}

/** 의미 색. 값은 design-system 저장소 v3.0.0 `tokens/semantic/color.json`. */
@Immutable
data class MoaMapColors(
    val textNormal: Color,
    val textAlternative: Color,
    val textAssistive: Color,
    val textDisable: Color,
    val textWhite: Color,
    val backgroundPrimary: Color,
    val backgroundSecondary: Color,
    val backgroundDim: Color,
    /** 화면 위에 떠 있는 바의 바탕. 비치는 색이라 뒤를 흐려서 함께 쓴다. */
    val backgroundFloating: Color,
    val statusError: Color,
    val statusCaution: Color,
    val statusSuccess: Color,
    val lineNormal: Color,
    val lineAlternative: Color,
)

/** 다크 테마는 없다. */
internal val MoaMapLightColors = MoaMapColors(
    textNormal = MoaMapPrimitiveColors.Primary950,
    textAlternative = MoaMapPrimitiveColors.Primary750,
    textAssistive = MoaMapPrimitiveColors.Primary550,
    textDisable = MoaMapPrimitiveColors.Primary250,
    textWhite = MoaMapPrimitiveColors.White,
    backgroundPrimary = MoaMapPrimitiveColors.BackgroundPrimary,
    backgroundSecondary = MoaMapPrimitiveColors.BackgroundSecondary,
    backgroundDim = MoaMapPrimitiveColors.BackgroundDim,
    backgroundFloating = MoaMapPrimitiveColors.White40,
    statusError = MoaMapPrimitiveColors.StatusError,
    statusCaution = MoaMapPrimitiveColors.StatusCaution,
    statusSuccess = MoaMapPrimitiveColors.StatusSuccess,
    lineNormal = MoaMapPrimitiveColors.Primary50,
    lineAlternative = MoaMapPrimitiveColors.Primary100,
)

/** Material 부품을 그대로 쓸 때 기본 보라색이 나오지 않게 새 색을 물린다. */
internal val MoaMapMaterialColorScheme = lightColorScheme(
    primary = MoaMapLightColors.textNormal,
    onPrimary = MoaMapLightColors.textWhite,
    background = MoaMapLightColors.backgroundPrimary,
    onBackground = MoaMapLightColors.textNormal,
    surface = MoaMapLightColors.backgroundPrimary,
    onSurface = MoaMapLightColors.textNormal,
    surfaceVariant = MoaMapLightColors.backgroundSecondary,
    onSurfaceVariant = MoaMapLightColors.textAlternative,
    error = MoaMapLightColors.statusError,
    onError = MoaMapLightColors.textWhite,
    outline = MoaMapLightColors.lineAlternative,
    outlineVariant = MoaMapLightColors.lineNormal,
)
