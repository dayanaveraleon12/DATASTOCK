import React, { useEffect, useState } from 'react';
import { NavLink, useLocation, useNavigate } from 'react-router';

import { ChevronRight, LogOut, Palette } from 'lucide-react';

import { useAppSelector } from 'app/config/store';
import { hasAnyAuthority } from 'app/shared/auth/private-route';

import { BrandMark } from '../brand-mark';
import { useTheme } from '../theme/use-theme';
import { displayName, initials } from '../user-display';

import { INavItem, INavSection, NAV_SECTIONS, roleLabel } from './nav-config';

export interface ISidebarProps {
  isOpenAPIEnabled: boolean;
  open: boolean;
  onNavigate: () => void;
}

const versionLabel = () => (VERSION.toLowerCase().startsWith('v') ? VERSION : `v${VERSION}`);

const itemIsVisible = (item: INavItem, authorities: string[], isOpenAPIEnabled: boolean) =>
  (!item.roles || hasAnyAuthority(authorities, item.roles)) && (!item.needsOpenApi || isOpenAPIEnabled);

const linkClass = ({ isActive }: { isActive: boolean }) => `ds-sidebar__link${isActive ? ' active' : ''}`;
const subLinkClass = ({ isActive }: { isActive: boolean }) => `ds-sidebar__link ds-sidebar__link--sub${isActive ? ' active' : ''}`;

const SidebarGroup = ({ section, items, onNavigate }: { section: INavSection; items: INavItem[]; onNavigate: () => void }) => {
  const { pathname } = useLocation();
  const containsCurrentPage = items.some(item => pathname === item.to || pathname.startsWith(`${item.to}/`));
  const [open, setOpen] = useState(containsCurrentPage);
  const Icon = section.icon;

  // Si navegas a una página de este grupo (por ejemplo desde un botón), el grupo se abre solo
  useEffect(() => {
    if (containsCurrentPage) setOpen(true);
  }, [containsCurrentPage]);

  return (
    <div>
      <button type="button" className="ds-sidebar__link" aria-expanded={open} onClick={() => setOpen(value => !value)}>
        {Icon && <Icon size={19} />}
        <span>{section.title}</span>
        <ChevronRight size={16} className="ds-sidebar__link__chevron" />
      </button>
      {open &&
        items.map(item => (
          <NavLink key={item.to} to={item.to} className={subLinkClass} onClick={onNavigate}>
            <span>{item.label}</span>
          </NavLink>
        ))}
    </div>
  );
};

export const Sidebar = ({ isOpenAPIEnabled, open, onNavigate }: ISidebarProps) => {
  const account = useAppSelector(state => state.authentication.account);
  const navigate = useNavigate();
  const { toggleTheme } = useTheme();
  const authorities: string[] = account?.authorities ?? [];
  const name = displayName(account);

  return (
    <aside className={`ds-sidebar${open ? ' is-open' : ''}`} data-cy="navbar" aria-label="Menú principal">
      <NavLink to="/dashboard" className="ds-sidebar__brand" onClick={onNavigate}>
        <BrandMark />
        <span>
          <span className="ds-sidebar__name">DataStock</span>
          <span className="ds-sidebar__meta">
            {versionLabel()} · {roleLabel(authorities)}
          </span>
        </span>
      </NavLink>

      <nav className="ds-sidebar__scroll">
        {NAV_SECTIONS.map(section => {
          const items = section.items.filter(item => itemIsVisible(item, authorities, isOpenAPIEnabled));
          if (items.length === 0) return null;

          if (section.collapsible) {
            return <SidebarGroup key={section.title} section={section} items={items} onNavigate={onNavigate} />;
          }

          return (
            <div key={section.title}>
              <div className="ds-sidebar__section">{section.title}</div>
              {items.map(item => (
                <NavLink key={item.to} to={item.to} end={item.end} className={linkClass} onClick={onNavigate} data-cy={`menu-${item.to}`}>
                  <item.icon size={19} />
                  <span>{item.label}</span>
                </NavLink>
              ))}
            </div>
          );
        })}

        <div className="ds-sidebar__section">Apariencia</div>
        <button type="button" className="ds-sidebar__link" onClick={toggleTheme}>
          <Palette size={19} />
          <span>Cambiar Tema</span>
        </button>
      </nav>

      <div className="ds-sidebar__footer">
        <span className="ds-avatar">{initials(name)}</span>
        <div className="ds-sidebar__user">
          <strong>{name}</strong>
          <span>{account?.email}</span>
        </div>
        <button type="button" className="ds-icon-btn" aria-label="Cerrar sesión" title="Cerrar sesión" onClick={() => navigate('/logout')}>
          <LogOut size={18} />
        </button>
      </div>
    </aside>
  );
};

export default Sidebar;
