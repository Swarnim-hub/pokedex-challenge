import { useState, useEffect } from 'react'
import SearchBar from './components/SearchBar'
import PokemonCard from './components/PokemonCard'
import './App.css'

function App() {
  const [pokemon, setPokemon] = useState(null)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState(null)

  const [allNames, setAllNames] = useState([])

  useEffect(() => {
    // Fetch all pokemon names for auto-complete
    fetch('http://localhost:8080/api/names')
      .then(res => res.json())
      .then(data => setAllNames(data))
      .catch(err => console.error("Failed to load names", err))
  }, [])

  const searchPokemon = async (name) => {
    if (!name) return
    setLoading(true)
    setError(null)
    setPokemon(null)
    try {
      const response = await fetch(`http://localhost:8080/api/pokemon/${name}`)
      if (!response.ok) {
        throw new Error('Pokemon not found!')
      }
      const data = await response.json()
      setPokemon(data)
    } catch (err) {
      setError(err.message)
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="app-container">
      <h1 className="pokedex-title">Pokédex</h1>
      <SearchBar onSearch={searchPokemon} suggestions={allNames} />

      {loading && <div className="loader">Searching the database...</div>}

      {error && (
        <div className="error-message">
          {error} 😭
        </div>
      )}

      {pokemon && <PokemonCard pokemon={pokemon} />}
    </div>
  )
}

export default App
