import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { opportunityService, favoriteService } from '../services/api';

function Opportunities() {
  const [opportunities, setOpportunities] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [searchTerm, setSearchTerm] = useState('');
  const navigate = useNavigate();

  useEffect(() => {
    fetchOpportunities();
  }, []);

  const fetchOpportunities = async () => {
    try {
      const response = await opportunityService.search({ keyword: searchTerm });
      setOpportunities(response.data.content || []);
      setLoading(false);
    } catch (err) {
      setError('Failed to load opportunities');
      setLoading(false);
    }
  };

  const handleSearch = (e) => {
    e.preventDefault();
    setLoading(true);
    fetchOpportunities();
  };

  const handleAddFavorite = async (opportunityId) => {
    try {
      await favoriteService.add(opportunityId, '');
      alert('Added to favorites!');
    } catch (err) {
      alert('Failed to add to favorites');
    }
  };

  const handleLogout = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
    navigate('/login');
  };

  if (loading) return <div style={{ textAlign: 'center', padding: '50px' }}>Loading...</div>;

  return (
    <div style={{ padding: '20px', maxWidth: '1200px', margin: '0 auto' }}>
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '30px' }}>
        <h1>Contract Opportunities</h1>
        <button onClick={handleLogout} style={{ padding: '8px 16px', cursor: 'pointer' }}>
          Logout
        </button>
      </div>

      <form onSubmit={handleSearch} style={{ marginBottom: '30px' }}>
        <input
          type="text"
          placeholder="Search opportunities..."
          value={searchTerm}
          onChange={(e) => setSearchTerm(e.target.value)}
          style={{ width: '70%', padding: '10px', marginRight: '10px' }}
        />
        <button type="submit" style={{ padding: '10px 20px', backgroundColor: '#007bff', color: 'white', border: 'none', cursor: 'pointer' }}>
          Search
        </button>
      </form>

      {error && <div style={{ color: 'red', marginBottom: '20px' }}>{error}</div>}

      <div>
        {opportunities.length === 0 ? (
          <p>No opportunities found. Try searching or wait for the SAM.gov sync (resets tomorrow).</p>
        ) : (
          opportunities.map((opp) => (
            <div key={opp.id} style={{ border: '1px solid #ddd', padding: '20px', marginBottom: '20px', borderRadius: '5px' }}>
              <h3>{opp.title}</h3>
              <p><strong>Notice ID:</strong> {opp.samOpportunityId}</p>
              <p><strong>Type:</strong> {opp.noticeType}</p>
              <p><strong>Agency:</strong> {opp.agency}</p>
              <p><strong>Posted:</strong> {new Date(opp.postedDate).toLocaleDateString()}</p>
              {opp.responseDeadline && (
                <p><strong>Deadline:</strong> {new Date(opp.responseDeadline).toLocaleDateString()}</p>
              )}
              <p>{opp.description?.substring(0, 200)}...</p>
              <button
                onClick={() => handleAddFavorite(opp.id)}
                style={{ padding: '8px 16px', backgroundColor: '#28a745', color: 'white', border: 'none', cursor: 'pointer', marginTop: '10px' }}
              >
                Add to Favorites
              </button>
            </div>
          ))
        )}
      </div>
    </div>
  );
}

export default Opportunities;