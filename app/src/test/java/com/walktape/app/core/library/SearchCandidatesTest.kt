package com.walktape.app.core.library

import androidx.sqlite.db.SupportSQLiteProgram
import java.lang.reflect.Proxy
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SearchCandidatesTest {
    @Test fun phoneCandidatesBindProfileFiltersAndOffsetWithoutAddingSearchTextToSql() {
        val filter = LibraryFilter(query = "Beyoncé %_\\'", genre = "Rock' OR 1=1 --", year = 2026, offlineOnly = true)
        val query = BrowseQueries.searchCandidates(BrowseKind.SONG, 9L, filter, 30)
        val bindings = linkedMapOf<Int, Any>()
        val program = Proxy.newProxyInstance(
            SupportSQLiteProgram::class.java.classLoader,
            arrayOf(SupportSQLiteProgram::class.java),
        ) { _, method, args ->
            check(method.name == "bindLong" || method.name == "bindString")
            bindings[args[0] as Int] = args[1]
            null
        } as SupportSQLiteProgram

        query.bindTo(program)

        assertEquals(mapOf(1 to 9L, 2 to filter.genre, 3 to 2026L, 4 to 30L), bindings)
        assertFalse(query.sql.contains(filter.query))
        assertFalse(query.sql.contains(filter.genre!!))
        assertFalse(query.sql.contains("LIKE"))
        assertTrue(query.sql.contains("l.profileId=e.profileId"))
        assertTrue(query.sql.endsWith("ORDER BY e.title COLLATE NOCASE, e.id LIMIT -1 OFFSET ?"))
    }
}
