import React from 'react';

import MenuItem from 'app/shared/layout/menus/menu-item';

const EmpleadoMenu = () => {
  return (
    <>
      {/* prettier-ignore */}
      <MenuItem icon="th-large" to="/categoria">
        Categoria
      </MenuItem>
      <MenuItem icon="spell-check" to="/marca">
        Marca
      </MenuItem>
      <MenuItem icon="boxes-packing" to="/presentacion">
        Presentacion
      </MenuItem>
      <MenuItem icon="dolly-box" to="/producto">
        Producto
      </MenuItem>
      <MenuItem icon="list-squares" to="/lote">
        Lote
      </MenuItem>
      <MenuItem icon="street-view" to="/producto-sitio">
        Producto Sitio
      </MenuItem>
      <MenuItem icon="truck" to="/remision">
        Remision
      </MenuItem>
      <MenuItem icon="people-carry" to="/traslado">
        Traslado
      </MenuItem>
      {/* jhipster-needle-add-entity-to-menu - JHipster will add entities to the menu here */}
    </>
  );
};

export default EmpleadoMenu;
