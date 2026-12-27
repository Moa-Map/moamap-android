package com.moamap.app.core.designsystem.a11y

import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.text
import androidx.compose.ui.text.AnnotatedString

/**
 * 누르는 요소 자체에 [label] 을 이름으로 붙인다. 단어장([A11yLabels])의 문구를 넘기고, `clickable` 바로 뒤에 건다.
 *
 * 안쪽 글자 · 아이콘의 시맨틱은 지운다. 하나라도 남아 있으면 Compose 가 이름을 가짜 자식 노드로 내려서
 * 누르는 노드가 이름도 역할도 없는 요소로 남는다. 같은 요소에 건 `clickable` 의 역할과 상태는 지워지지 않는다.
 */
internal fun Modifier.a11yLabel(label: String): Modifier = clearAndSetSemantics { contentDescription = label }

/** [a11yLabel] 과 같되, 보이는 글자가 곧 이름인 버튼에 쓴다. */
internal fun Modifier.a11yVisibleText(visibleText: String): Modifier =
    clearAndSetSemantics { text = AnnotatedString(visibleText) }
