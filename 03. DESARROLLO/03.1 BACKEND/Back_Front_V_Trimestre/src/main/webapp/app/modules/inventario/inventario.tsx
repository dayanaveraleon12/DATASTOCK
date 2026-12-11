import React, { useMemo, useState } from 'react';
import { Form } from 'react-bootstrap';
import { Link } from 'react-router';

import dayjs from 'dayjs';
import { ArrowDownToLine, BarChart3, Package, Plus, Search, Store } from 'lucide-react';

import { useAppSelector } from 'app/config/store';
import { hasAnyAuthority } from 'app/shared/auth/private-route';
import { Authority } from 'app/shared/jhipster/constants';

import { LOW_STOCK_LIMIT } from '../dashboard/use-dashboard-data';

import { IInventoryRow, useInventoryData } from './use-inventory-data';

const TOTAL_TAB = 'total';
const ALL = 'all';
const EXPIRING_SOON_DAYS = 30;

type ExpiryFilter = typeof ALL | 'valid' | 'soon' | 'expired';

const expiryState = (row: IInventoryRow): 'none' | 'valid' | 'soon' | 'expired' => {
  if (!row.expiry) return 'none';
  const days = row.expiry.startOf('day').diff(dayjs().startOf('day'), 'day');
  if (days < 0) return 'expired';
  if (days <= EXPIRING_SOON_DAYS) return 'soon';
  return 'valid';
};

const stockPillClass = (stock: number) => (stock <= 0 ? 'ds-pill--out' : stock < LOW_STOCK_LIMIT ? 'ds-pill--low' : 'ds-pill--ok');

/** En la pestaña "Stock Total" se suman las unidades de todos los sitios por producto y lote. */
const sumAcrossSites = (rows: IInventoryRow[]): IInventoryRow[] => {
  const grouped = new Map<string, IInventoryRow>();
  rows.forEach(row => {
    const key = `${row.productId}-${row.lot}`;
    const existing = grouped.get(key);
    grouped.set(key, existing ? { ...existing, stock: existing.stock + row.stock } : { ...row, key, siteId: undefined });
  });
  return [...grouped.values()];
};

const uniqueSorted = (values: string[]) =>
  [...new Set(values.filter(value => value && value !== '—'))].sort((a, b) => a.localeCompare(b, 'es'));

export const Inventario = () => {
  const { loading, failed, sites, rows } = useInventoryData();
  const authorities = useAppSelector(state => state.authentication.account?.authorities);
  const isManager = hasAnyAuthority(authorities, [Authority.EMPRESARIO, Authority.BODEGA]);

  const [selectedTab, setSelectedTab] = useState<string>('');
  const [query, setQuery] = useState('');
  const [category, setCategory] = useState(ALL);
  const [brand, setBrand] = useState(ALL);
  const [expiry, setExpiry] = useState<ExpiryFilter>(ALL);

  // Hasta que el usuario elija otra, se muestra la primera pestaña (normalmente la Bodega)
  const activeTab = selectedTab || (sites[0] ? String(sites[0].id) : TOTAL_TAB);

  const tabRows = useMemo(
    () => (activeTab === TOTAL_TAB ? sumAcrossSites(rows) : rows.filter(row => String(row.siteId) === activeTab)),
    [rows, activeTab],
  );

  const categories = useMemo(() => uniqueSorted(tabRows.map(row => row.category)), [tabRows]);
  const brands = useMemo(() => uniqueSorted(tabRows.map(row => row.brand)), [tabRows]);

  const visibleRows = useMemo(() => {
    const text = query.trim().toLowerCase();
    return tabRows.filter(row => {
      if (text && ![row.name, row.brand, row.lot].some(value => value.toLowerCase().includes(text))) return false;
      if (category !== ALL && row.category !== category) return false;
      if (brand !== ALL && row.brand !== brand) return false;
      if (expiry !== ALL && expiryState(row) !== expiry) return false;
      return true;
    });
  }, [tabRows, query, category, brand, expiry]);

  return (
    <div data-cy="inventario">
      <header className="ds-page-head">
        <div>
          <h1>Inventario</h1>
          <p>Gestión de productos y existencias</p>
        </div>
        <div className="ds-page-head__actions">
          {isManager && (
            <Link to="/salida/new" className="btn btn-secondary">
              <ArrowDownToLine size={16} className="me-2" />
              Salida de Inventario
            </Link>
          )}
          <Link to="/producto-sitio/new" className="btn btn-primary" data-cy="entityCreateButton">
            <Plus size={16} className="me-2" />
            Agregar Inventario
          </Link>
        </div>
      </header>

      <div className="ds-tabs" role="tablist" aria-label="Sitios">
        {sites.map(site => (
          <button
            key={site.id}
            type="button"
            role="tab"
            aria-selected={activeTab === String(site.id)}
            className={activeTab === String(site.id) ? 'is-active' : ''}
            onClick={() => setSelectedTab(String(site.id))}
          >
            {site.nombre}
          </button>
        ))}
        <button
          type="button"
          role="tab"
          aria-selected={activeTab === TOTAL_TAB}
          className={activeTab === TOTAL_TAB ? 'is-active' : ''}
          onClick={() => setSelectedTab(TOTAL_TAB)}
        >
          <BarChart3 size={16} />
          Stock Total
        </button>
        {isManager && (
          <Link to="/sitio/new" className="is-dashed">
            <Plus size={16} />
            Crear tienda
          </Link>
        )}
      </div>

      <label className="ds-search">
        <Search size={18} aria-hidden="true" />
        <input
          type="search"
          value={query}
          onChange={event => setQuery(event.target.value)}
          placeholder="Buscar productos por nombre, marca o lote..."
          aria-label="Buscar productos"
        />
      </label>

      <section className="ds-filters" aria-label="Filtros avanzados">
        <h3>Filtros avanzados</h3>
        <div className="ds-filters__grid">
          <div>
            <Form.Label htmlFor="filter-category">Categoría</Form.Label>
            <Form.Select id="filter-category" value={category} onChange={event => setCategory(event.target.value)}>
              <option value={ALL}>Todas las categorías</option>
              {categories.map(name => (
                <option key={name} value={name}>
                  {name}
                </option>
              ))}
            </Form.Select>
          </div>
          <div>
            <Form.Label htmlFor="filter-brand">Marca</Form.Label>
            <Form.Select id="filter-brand" value={brand} onChange={event => setBrand(event.target.value)}>
              <option value={ALL}>Todas las marcas</option>
              {brands.map(name => (
                <option key={name} value={name}>
                  {name}
                </option>
              ))}
            </Form.Select>
          </div>
          <div>
            <Form.Label htmlFor="filter-expiry">Estado de Vencimiento</Form.Label>
            <Form.Select id="filter-expiry" value={expiry} onChange={event => setExpiry(event.target.value as ExpiryFilter)}>
              <option value={ALL}>Todos los productos</option>
              <option value="valid">Vigentes</option>
              <option value="soon">Por vencer (30 días)</option>
              <option value="expired">Vencidos</option>
            </Form.Select>
          </div>
        </div>
      </section>

      {failed ? (
        <div className="alert alert-danger">No se pudo cargar el inventario. Revisa tu conexión e inténtalo de nuevo.</div>
      ) : (
        <div className="ds-table-card">
          {visibleRows.length > 0 ? (
            <table className="table table-hover">
              <thead>
                <tr>
                  <th>Producto</th>
                  <th>Marca</th>
                  <th>Presentación</th>
                  <th>Stock</th>
                  <th>Lote</th>
                  <th>Vencimiento</th>
                </tr>
              </thead>
              <tbody>
                {visibleRows.map(row => (
                  <tr key={row.key} data-cy="entityTable">
                    <td>
                      <span className="ds-product">
                        <span className="ds-product__icon">
                          <Package size={20} />
                        </span>
                        {row.name}
                      </span>
                    </td>
                    <td>
                      <strong>{row.brand}</strong>
                    </td>
                    <td className="text-muted">{row.presentation}</td>
                    <td>
                      <span className={`ds-pill ${stockPillClass(row.stock)}`}>{row.stock}</span>
                    </td>
                    <td className="ds-mono text-muted">{row.lot}</td>
                    <td className={`ds-mono ds-expiry--${expiryState(row)}`}>{row.expiry ? row.expiry.format('D/M/YYYY') : '—'}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          ) : (
            <div className="ds-empty">
              <span className="ds-empty__icon">
                <Store size={26} />
              </span>
              <span>
                {loading
                  ? 'Cargando inventario...'
                  : tabRows.length === 0
                    ? 'Este sitio todavía no tiene productos. Usa "Agregar Inventario" para registrar el primero.'
                    : 'Ningún producto coincide con la búsqueda o los filtros.'}
              </span>
            </div>
          )}
        </div>
      )}
    </div>
  );
};

export default Inventario;
