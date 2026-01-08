import { useState, useEffect, useRef } from 'react'

function SearchBar({ onSearch, suggestions = [] }) {
    const [term, setTerm] = useState('')
    const [filtered, setFiltered] = useState([])
    const [showDocs, setShowDocs] = useState(false)

    const wrapperRef = useRef(null)

    useEffect(() => {
        if (term.length > 1 && suggestions.length > 0) {
            const matches = suggestions.filter(s =>
                s.toLowerCase().includes(term.toLowerCase())
            ).slice(0, 10); // Limit to 10
            setFiltered(matches);
            setShowDocs(true);
        } else {
            setFiltered([]);
            setShowDocs(false);
        }
    }, [term, suggestions])

    // Click outside to close
    useEffect(() => {
        function handleClickOutside(event) {
            if (wrapperRef.current && !wrapperRef.current.contains(event.target)) {
                setShowDocs(false);
            }
        }
        document.addEventListener("mousedown", handleClickOutside);
        return () => {
            document.removeEventListener("mousedown", handleClickOutside);
        };
    }, [wrapperRef]);

    const handleSubmit = (e) => {
        e.preventDefault()
        setShowDocs(false)
        onSearch(term)
    }

    const handleSuggestionClick = (name) => {
        setTerm(name)
        setFiltered([])
        setShowDocs(false)
        onSearch(name)
    }

    return (
        <div className="search-container" ref={wrapperRef}>
            <form onSubmit={handleSubmit} style={{ width: '100%', display: 'flex', justifyContent: 'center', position: 'relative' }}>
                <input
                    type="text"
                    className="search-input"
                    placeholder="SEARCH TARGET..."
                    value={term}
                    onChange={(e) => setTerm(e.target.value)}
                    onFocus={() => term.length > 1 && setShowDocs(true)}
                />

                {showDocs && filtered.length > 0 && (
                    <ul className="suggestions-list">
                        {filtered.map(name => (
                            <li
                                key={name}
                                className="suggestion-item"
                                onClick={() => handleSuggestionClick(name)}
                            >
                                {name}
                            </li>
                        ))}
                    </ul>
                )}
            </form>
        </div>
    )
}

export default SearchBar
