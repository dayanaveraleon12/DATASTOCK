import React from 'react';
import { Link } from 'react-router';

import { Activity, ArrowUpRight, Package, TriangleAlert, TrendingUp, Users } from 'lucide-react';

import { useAppSelector } from 'app/config/store';
import { hasAnyAuthority } from 'app/shared/auth/private-route';
import { Authority } from 'app/shared/jhipster/constants';

import BarChart from './bar-chart';
import { LOW_STOCK_LIMIT, useDashboardData } from './use-dashboard-data';

const number = (value: number) => new Intl.NumberFormat('es-CO').format(value);

export const Dashboard = () => {
  const authorities = useAppSelector(state => state.authentication.account?.authorities);
  const canSeeUsers = hasAnyAuthority(authorities, [Authority.ADMIN]);
  const data = useDashboardData(canSeeUsers);

  const showUsersCard = canSeeUsers && data.usersCount !== null;

  return (
    <div data-cy="dashboard">
      <header className="ds-page-head">
        <div>
          <h1>Dashboard</h1>
          <p>Vista general del sistema de inventario</p>
        </div>
      </header>

      <section className="ds-stats" aria-label="Resumen">
        <Link to="/inventario" className="ds-stat">
          <ArrowUpRight className="ds-stat__arrow" size={16} />
          <span className="ds-stat__icon ds-stat__icon--green">
            <Package size={22} />
          </span>
          <span className="ds-stat__value">{data.loading ? '—' : number(data.totalStock)}</span>
          <span className="ds-stat__label">Total en Stock</span>
          <span className="ds-stat__hint">Unidades activas</span>
        </Link>

        {showUsersCard ? (
          <Link to="/admin/user-management" className="ds-stat">
            <ArrowUpRight className="ds-stat__arrow" size={16} />
            <span className="ds-stat__icon ds-stat__icon--blue">
              <Users size={22} />
            </span>
            <span className="ds-stat__value">{number(data.usersCount ?? 0)}</span>
            <span className="ds-stat__label">Usuarios</span>
            <span className="ds-stat__hint">Sistema colaborativo</span>
          </Link>
        ) : (
          <Link to="/sitio" className="ds-stat">
            <ArrowUpRight className="ds-stat__arrow" size={16} />
            <span className="ds-stat__icon ds-stat__icon--blue">
              <Users size={22} />
            </span>
            <span className="ds-stat__value">{data.loading ? '—' : number(data.sitesCount)}</span>
            <span className="ds-stat__label">Sitios</span>
            <span className="ds-stat__hint">Bodega y tiendas</span>
          </Link>
        )}

        <Link to="/inventario" className="ds-stat">
          <ArrowUpRight className="ds-stat__arrow" size={16} />
          <span className="ds-stat__icon ds-stat__icon--orange">
            <TriangleAlert size={22} />
          </span>
          <span className="ds-stat__value">{data.loading ? '—' : number(data.lowStock.length)}</span>
          <span className="ds-stat__label">Stock Bajo</span>
          <span className="ds-stat__hint">Productos &lt; {LOW_STOCK_LIMIT} unidades</span>
        </Link>

        <Link to="/producto" className="ds-stat">
          <ArrowUpRight className="ds-stat__arrow" size={16} />
          <span className="ds-stat__icon ds-stat__icon--purple">
            <Activity size={22} />
          </span>
          <span className="ds-stat__value">{data.loading ? '—' : number(data.productsCount)}</span>
          <span className="ds-stat__label">Productos</span>
          <span className="ds-stat__hint">Registros totales</span>
        </Link>
      </section>

      <div className="ds-panels">
        <section className="ds-panel">
          <div className="ds-panel__head">
            <div>
              <h2>Top 10 productos más surtidos</h2>
              <p>Ordenados por unidades remitidas</p>
            </div>
            <TrendingUp size={18} color="var(--ds-green-text)" aria-hidden="true" />
          </div>
          {data.topProducts.length > 0 ? (
            <BarChart items={data.topProducts} />
          ) : (
            <div className="ds-empty">{data.loading ? 'Cargando datos...' : 'Aún no hay remisiones para mostrar en la gráfica.'}</div>
          )}
        </section>

        <section className="ds-panel">
          <div className="ds-panel__head">
            <h2>
              <TriangleAlert size={18} color={data.lowStock.length > 0 ? 'var(--ds-orange)' : 'var(--ds-green-text)'} />
              {data.lowStock.length > 0 ? 'Stock bajo' : 'Stock OK'}
            </h2>
          </div>
          {data.lowStock.length === 0 ? (
            <div className="ds-empty">
              <span className="ds-empty__icon">
                <Package size={28} />
              </span>
              <span>{data.loading ? 'Cargando datos...' : 'Todos los productos tienen stock suficiente'}</span>
            </div>
          ) : (
            <ul className="ds-low-list">
              {data.lowStock.slice(0, 8).map(item => (
                <li key={item.id}>
                  <span>
                    <strong>{item.product}</strong>
                    <br />
                    <small className="text-muted">{item.site}</small>
                  </span>
                  <span className="ds-pill ds-pill--low">{item.units}</span>
                </li>
              ))}
            </ul>
          )}
        </section>
      </div>
    </div>
  );
};

export default Dashboard;
