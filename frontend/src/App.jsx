import { useState } from 'react';
import { Package, Search, ArrowRight, AlertCircle, Truck, MapPin, CheckCircle, AlertTriangle, Info } from 'lucide-react';

export default function App() {
  const [guia, setGuia] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [data, setData] = useState(null);

  const API_URL = 'http://localhost:8080/api/tracking';
  const TOKEN = 'Bearer logistica2024';

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setData(null);

    const checkGuia = guia.trim();
    if (!checkGuia) {
      setError('Por favor ingresa un número de guía.');
      return;
    }

    const regex = /^[a-zA-Z0-9-]+$/;
    if (!regex.test(checkGuia)) {
      setError('El número de guía contiene caracteres especiales no válidos.');
      return;
    }

    setLoading(true);

    try {
      const response = await fetch(`${API_URL}/${encodeURIComponent(checkGuia)}`, {
        headers: {
          'Authorization': TOKEN
        }
      });

      const result = await response.json();

      if (!response.ok) {
        setError(result.error || 'Ocurrió un error al buscar la guía.');
        return;
      }

      // Reverse history so newest is at the top
      if (result.historial && Array.isArray(result.historial)) {
        result.historial = [...result.historial].reverse();
      }

      setData(result);
    } catch (err) {
      setError('Error de conexión con el servidor.');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const getStatusIcon = (estado) => {
    const est = estado.toLowerCase();
    if (est.includes('entregado')) {
      return { icon: <CheckCircle size={32} />, color: 'var(--success-color)' };
    }
    if (est.includes('aduana') || est.includes('retenido')) {
      return { icon: <AlertTriangle size={32} />, color: 'var(--warning-color)' };
    }
    return { icon: <Truck size={32} />, color: 'var(--primary-color)' };
  };

  return (
    <>
      <div className="app-background"></div>
      
      <main className="container">
        <header className="header">
          <div className="logo-container">
            <Package className="logo-icon" />
            <h1>LogisTrack Express</h1>
          </div>
          <p className="subtitle">Rastrea tu envío en tiempo real</p>
        </header>

        <section className="search-section glass-panel">
          <form onSubmit={handleSubmit} className="search-form">
            <div className="input-group">
              <Search className="search-icon" />
              <input 
                type="text" 
                value={guia}
                onChange={(e) => setGuia(e.target.value)}
                className="search-input" 
                placeholder="Ingresa tu número de guía (Ej: TRK-1001)" 
                autoComplete="off" 
              />
            </div>
            <button type="submit" className="btn-primary" disabled={loading}>
              <span>Consultar</span>
              <ArrowRight className="btn-icon" size={20} />
            </button>
          </form>
          {error && (
            <div className="error-message">
              <AlertCircle size={18} />
              <span>{error}</span>
            </div>
          )}
        </section>

        {loading && (
          <div className="loading-state">
            <div className="spinner"></div>
            <p>Buscando información...</p>
          </div>
        )}

        {data && !loading && (
          <section className="results-section">
            <div className="status-card current-status-panel glass-panel">
              <div className="status-header">
                <h2>Estado Actual</h2>
                <span className="guia-number">{data.guia}</span>
              </div>
              <div className="status-main">
                <div 
                  className="status-icon-large" 
                  style={{ color: getStatusIcon(data.estadoActual).color }}
                >
                  {getStatusIcon(data.estadoActual).icon}
                </div>
                <div className="status-info">
                  <h3 className="status-title text-gradient">{data.estadoActual}</h3>
                  <p className="status-location">
                    <MapPin size={16} />
                    <span>{data.ubicacionActual}</span>
                  </p>
                </div>
              </div>
            </div>

            <div className="timeline-container glass-panel">
              <h3>Historial de Ruta</h3>
              <div className="timeline">
                {data.historial && data.historial.map((evento, index) => {
                  const dateObj = new Date(evento.fechaHora);
                  const dateStr = dateObj.toLocaleDateString('es-ES', { 
                    day: '2-digit', month: 'short', year: 'numeric' 
                  });
                  const timeStr = dateObj.toLocaleTimeString('es-ES', { 
                    hour: '2-digit', minute:'2-digit' 
                  });

                  return (
                    <div 
                      key={index}
                      className={`timeline-item ${index === 0 ? 'active' : ''}`}
                      style={{ animationDelay: `${index * 0.15}s` }}
                    >
                      <div className="timeline-date">{dateStr} • {timeStr}</div>
                      <div className="timeline-content">
                        <div className="timeline-title">{evento.estado}</div>
                        <div className="timeline-loc">{evento.ubicacion}</div>
                        {evento.nota && (
                          <div style={{ marginTop: '8px', fontSize: '0.85rem', color: '#d29922', display: 'flex', alignItems: 'center', gap: '4px' }}>
                            <Info size={14} /> {evento.nota}
                          </div>
                        )}
                      </div>
                    </div>
                  );
                })}
              </div>
            </div>
          </section>
        )}
      </main>
    </>
  );
}
