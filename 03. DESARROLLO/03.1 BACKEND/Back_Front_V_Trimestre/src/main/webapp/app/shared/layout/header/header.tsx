import React, { useEffect, useRef } from 'react';
import { Dropdown } from 'react-bootstrap';
import { Link, useNavigate } from 'react-router';

import { LogOut, Menu } from 'lucide-react';
import LoadingBar, { LoadingBarRef } from 'react-top-loading-bar';

import { useAppSelector } from 'app/config/store';

import { displayName, initials } from '../user-display';

export interface IHeaderProps {
  /** Abre el menú lateral (solo se ve en pantallas pequeñas). */
  onMenuClick: () => void;
}

/** Barra superior: botón de menú (móvil), usuario con sus opciones y botón de salir. */
const Header = ({ onMenuClick }: IHeaderProps) => {
  const loadingBarRef = useRef<LoadingBarRef>(null);
  const loadingCount = useAppSelector(state => state.loadingBar.count);
  const account = useAppSelector(state => state.authentication.account);
  const navigate = useNavigate();
  const name = displayName(account);

  useEffect(() => {
    if (loadingCount > 0) {
      loadingBarRef.current?.continuousStart();
    } else {
      loadingBarRef.current?.complete();
    }
  }, [loadingCount]);

  return (
    <header id="app-header" className="ds-topbar" data-cy="topbar">
      <LoadingBar ref={loadingBarRef} className="loading-bar" color="#22c55e" />
      <button type="button" className="ds-icon-btn ds-topbar__menu-btn" aria-label="Abrir menú" onClick={onMenuClick}>
        <Menu size={22} />
      </button>

      <Dropdown align="end" id="account-menu" data-cy="accountMenu">
        <Dropdown.Toggle as="button" type="button" className="ds-topbar__user btn btn-link p-0 border-0 text-decoration-none">
          <span className="ds-avatar">{initials(name)}</span>
          <span>{name}</span>
        </Dropdown.Toggle>
        <Dropdown.Menu>
          <Dropdown.Item as={Link} to="/account/settings" data-cy="settings">
            Ajustes
          </Dropdown.Item>
          <Dropdown.Item as={Link} to="/account/password" data-cy="passwordItem">
            Contraseña
          </Dropdown.Item>
        </Dropdown.Menu>
      </Dropdown>

      <button
        type="button"
        className="ds-icon-btn"
        aria-label="Cerrar sesión"
        title="Cerrar sesión"
        data-cy="logout"
        onClick={() => navigate('/logout')}
      >
        <LogOut size={18} />
      </button>
    </header>
  );
};

export default Header;
