package com.holdemgto.app.data

/**
 * 용어 본문 번역 병합본.
 *
 * 언어별 원본은 GlossaryTranslationsEn/Zh/Ja/Vi 파일에 id -> GlossaryText 로 들어 있고,
 * 여기서는 id 기준으로 { 언어 -> 본문 } 맵으로 합친다. GlossaryData.entries 가 이를 병합한다.
 */
object GlossaryTranslations {
    val byId: Map<String, Map<AppLanguage, GlossaryText>> =
        (GlossaryTranslationsEn.texts.keys +
            GlossaryTranslationsZh.texts.keys +
            GlossaryTranslationsJa.texts.keys +
            GlossaryTranslationsVi.texts.keys +
            GlossaryTranslationsEs.texts.keys +
            GlossaryTranslationsPt.texts.keys +
            GlossaryTranslationsFr.texts.keys)
            .toSet()
            .associateWith { id ->
                buildMap {
                    GlossaryTranslationsEn.texts[id]?.let { put(AppLanguage.EN, it) }
                    GlossaryTranslationsZh.texts[id]?.let { put(AppLanguage.ZH, it) }
                    GlossaryTranslationsJa.texts[id]?.let { put(AppLanguage.JA, it) }
                    GlossaryTranslationsVi.texts[id]?.let { put(AppLanguage.VI, it) }
                    GlossaryTranslationsEs.texts[id]?.let { put(AppLanguage.ES, it) }
                    GlossaryTranslationsPt.texts[id]?.let { put(AppLanguage.PT, it) }
                    GlossaryTranslationsFr.texts[id]?.let { put(AppLanguage.FR, it) }
                }
            }
            .filterValues { it.isNotEmpty() }
}
