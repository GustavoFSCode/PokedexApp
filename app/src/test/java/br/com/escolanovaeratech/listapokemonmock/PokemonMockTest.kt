package br.com.escolanovaeratech.listapokemonmock

import br.com.escolanovaeratech.listapokemonmock.data.PokemonMock
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PokemonMockTest {
    @Test
    fun blankSearchShowsTheFullCatalog() {
        assertEquals(PokemonMock.pokemons, PokemonMock.searchByName(""))
        assertEquals(PokemonMock.pokemons, PokemonMock.searchByName("  "))
    }

    @Test
    fun searchMatchesPartOfTheNameRegardlessOfCase() {
        assertEquals(listOf("Charmander"), PokemonMock.searchByName("ChAr").map { it.name })
    }

    @Test
    fun unknownNameReturnsNoEntries() {
        assertTrue(PokemonMock.searchByName("missing").isEmpty())
    }

    @Test
    fun detailLookupUsesTheSelectedPokemonId() {
        assertEquals("Charmander", PokemonMock.findById(4)?.name)
        assertNull(PokemonMock.findById(-1))
    }
}
