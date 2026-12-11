import React from 'react';

import MenuItem from 'app/shared/layout/menus/menu-item';

const EmpresarioMenu = () => {
  return (
    <>
      {/* prettier-ignore */}
      <MenuItem icon="id-card" to="/tipo-documento">
        Tipo Documento
      </MenuItem>
      <MenuItem icon="circle-user" to="/cuenta">
        Cuenta
      </MenuItem>
      <MenuItem icon="th-large" to="/categoria">
        Categoria
      </MenuItem>
      <MenuItem icon="spell-check" to="/marca">
        Marca
      </MenuItem>
      <MenuItem icon="boxes-packing" to="/presentacion">
        Presentacion
      </MenuItem>
      <MenuItem icon="clipboard-check" to="/estado-producto">
        Estado Producto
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
      <MenuItem icon="box-open" to="/producto-sitio-salida">
        Producto Sitio Salida
      </MenuItem>
      <MenuItem icon="store" to="/sitio">
        Sitio
      </MenuItem>
      <MenuItem icon="user-gear" to="/cuenta-sitio">
        Cuenta Sitio
      </MenuItem>
      <MenuItem icon="barcode" to="/codigo">
        Codigo
      </MenuItem>
      <MenuItem icon="truck" to="/remision">
        Remision
      </MenuItem>
      <MenuItem icon="people-carry" to="/traslado">
        Traslado
      </MenuItem>
      <MenuItem icon="right-left" to="/traslado-producto-sitio">
        Traslado Producto Sitio
      </MenuItem>
      <MenuItem icon="circle-question" to="/motivo-salida">
        Motivo Salida
      </MenuItem>
      <MenuItem icon="arrow-right-from-bracket" to="/salida">
        Salida
      </MenuItem>
      {/* jhipster-needle-add-entity-to-menu - JHipster will add entities to the menu here */}
    </>
  );
};

export default EmpresarioMenu;
