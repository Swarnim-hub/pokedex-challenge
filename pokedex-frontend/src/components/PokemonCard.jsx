function PokemonCard({ pokemon }) {
    // Stats mapping for nicer labels
    const getStatLabel = (name) => {
        const map = {
            'hp': 'HP',
            'attack': 'ATK',
            'defense': 'DEF',
            'special-attack': 'SpA',
            'special-defense': 'SpD',
            'speed': 'SPD'
        }
        return map[name] || name;
    }

    return (
        <div className="pokemon-card">
            <div className="pokemon-image-container">
                <img
                    src={pokemon.image}
                    alt={pokemon.name}
                    className="pokemon-img"
                />
            </div>

            <h2 className="pokemon-name">{pokemon.name}</h2>

            <div className="types-container">
                {pokemon.types.map(type => (
                    <span key={type} className={`type-badge type-${type}`}>
                        {type}
                    </span>
                ))}
            </div>

            <div className="metrics-container">
                <div className="metric-item">
                    <span className="metric-label">Height</span>
                    <span className="metric-value">{pokemon.height / 10} m</span>
                </div>
                <div className="metric-item">
                    <span className="metric-label">Weight</span>
                    <span className="metric-value">{pokemon.weight / 10} kg</span>
                </div>
            </div>

            <div className="stats-grid">
                {Object.entries(pokemon.stats).map(([name, value]) => {
                    const percentage = Math.min(100, (value / 150) * 100);
                    return (
                        <div key={name} className="stat-row">
                            <span className="stat-label">{getStatLabel(name)}</span>
                            <div className="stat-bar-bg">
                                <div
                                    className="stat-bar-fill"
                                    style={{ width: `${percentage}%` }}
                                ></div>
                            </div>
                            <span className="stat-value">{value}</span>
                        </div>
                    );
                })}
            </div>
        </div>
    )
}

export default PokemonCard
