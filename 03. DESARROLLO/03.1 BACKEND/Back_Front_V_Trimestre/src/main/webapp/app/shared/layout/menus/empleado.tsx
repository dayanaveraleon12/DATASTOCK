import React from 'react';

import EmpleadoMenuItems from 'app/entities/menu-empleado';

import { NavDropdown } from './menu-components';

export const EmpleadoMenu = () => (
  <NavDropdown icon="user-tie" name="Empleado" id="empleado-menu" data-cy="entity" style={{ maxHeight: '80vh', overflow: 'auto' }}>
    <EmpleadoMenuItems/>
  </NavDropdown>
);