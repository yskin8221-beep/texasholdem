package com.holdemgto.app

import com.holdemgto.app.model.AppTab
import com.holdemgto.app.model.TabOrder
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AppTabOrderTest {

    @Test
    fun decodeNullOrBlankReturnsDefaultOrder() {
        assertEquals(TabOrder.DEFAULT_ORDER, TabOrder.decode(null))
        assertEquals(TabOrder.DEFAULT_ORDER, TabOrder.decode(""))
        assertEquals(TabOrder.DEFAULT_ORDER, TabOrder.decode("   "))
    }

    @Test
    fun decodePreservesSavedOrderAndRoundTrips() {
        val custom = listOf(
            AppTab.POT_ODDS, AppTab.GLOSSARY, AppTab.RANGE,
            AppTab.RIVER, AppTab.SIMULATOR, AppTab.TRAINER
        )
        val encoded = TabOrder.encode(custom)
        assertEquals("POT_ODDS,GLOSSARY,RANGE,RIVER,SIMULATOR,TRAINER", encoded)
        assertEquals(custom, TabOrder.decode(encoded))
    }

    @Test
    fun decodeIgnoresUnknownDuplicatesAndAppendsMissingTabs() {
        // 알 수 없는 이름/중복은 제거되고, 누락 탭은 기본 순서대로 뒤에 붙는다.
        val decoded = TabOrder.decode("POT_ODDS,UNKNOWN,POT_ODDS,range, ,RIVER")
        assertEquals(AppTab.POT_ODDS, decoded[0])
        assertEquals(AppTab.RANGE, decoded[1])
        assertEquals(AppTab.RIVER, decoded[2])
        assertEquals(AppTab.entries.size, decoded.size)
        assertEquals(AppTab.entries.toSet(), decoded.toSet())
        // 뒤에 붙은 나머지는 기본 순서(선언 순서)를 유지한다.
        val tail = decoded.drop(3)
        assertTrue(tail.all { it in TabOrder.DEFAULT_ORDER })
        assertEquals(
            TabOrder.DEFAULT_ORDER.filter { it !in decoded.take(3) },
            tail
        )
    }

    @Test
    fun movedSwapsAndRelocatesTabs() {
        val order = TabOrder.DEFAULT_ORDER
        // 인접 스왑 (드래그 기본 동작)
        val swapped = TabOrder.moved(order, 0, 1)
        assertEquals(order[1], swapped[0])
        assertEquals(order[0], swapped[1])
        assertEquals(order.size, swapped.size)

        // 긴 이동
        val movedFar = TabOrder.moved(order, 0, order.lastIndex)
        assertEquals(AppTab.POT_ODDS, movedFar.dropLast(1).last())
        assertEquals(AppTab.RANGE, movedFar.last())

        // 범위 밖/동일 위치는 원본 유지
        assertEquals(order, TabOrder.moved(order, 1, 1))
        assertEquals(order, TabOrder.moved(order, -1, 2))
        assertEquals(order, TabOrder.moved(order, 2, 99))
    }
}
