import { describe, expect, it } from 'vitest';
import React from 'react';
import { MemoryRouter } from 'react-router';

import { render, screen } from '@testing-library/react';
import { Provider } from 'react-redux';

import initStore from 'app/config/store';

import Header from './header';

describe('Header', () => {
  const renderHeader = () => {
    const store = initStore();
    return render(
      <Provider store={store}>
        <MemoryRouter>
          <Header onMenuClick={() => undefined} />
        </MemoryRouter>
      </Provider>,
    );
  };

  it('muestra la barra superior con el menú de la cuenta y el botón de cerrar sesión', () => {
    const { container } = renderHeader();

    expect(container.querySelector('[data-cy="topbar"]')).not.toBeNull();
    expect(container.querySelector('#account-menu')).not.toBeNull();
    expect(screen.getByLabelText('Cerrar sesión')).toBeTruthy();
  });

  it('incluye el botón que abre el menú lateral en pantallas pequeñas', () => {
    renderHeader();

    expect(screen.getByLabelText('Abrir menú')).toBeTruthy();
  });
});
