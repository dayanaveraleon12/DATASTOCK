import React from 'react';

import EmpresarioMenuItems from 'app/entities/menu-empresario';

import { NavDropdown } from './menu-components';

export const EmpresarioMenu = () => (
  <NavDropdown icon="briefcase" name="Empresario" id="empresario-menu" data-cy="entity" style={{ maxHeight: '80vh', overflow: 'auto' }}>
    <EmpresarioMenuItems/>
  </NavDropdown>
);
