import React, { useEffect } from 'react';
import { Button, Col, Row } from 'react-bootstrap';
import { Link, useParams } from 'react-router';
import {} from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './producto-sitio-salida.reducer';

export const ProductoSitioSalidaDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id!));
  }, []);

  const productoSitioSalidaEntity = useAppSelector(state => state.productoSitioSalida.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="productoSitioSalidaDetailsHeading">Producto Sitio Salida</h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">ID</span>
          </dt>
          <dd>{productoSitioSalidaEntity.id}</dd>
          <dt>Producto Sitio</dt>
          <dd>{productoSitioSalidaEntity.productoSitio ? productoSitioSalidaEntity.productoSitio.id : ''}</dd>
          <dt>Salida</dt>
          <dd>{productoSitioSalidaEntity.salida ? productoSitioSalidaEntity.salida.id : ''}</dd>
        </dl>
        <Button as={Link as any} to="/producto-sitio-salida" replace variant="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" /> <span className="d-none d-md-inline">Volver</span>
        </Button>
        &nbsp;
        <Button as={Link as any} to={`/producto-sitio-salida/${productoSitioSalidaEntity.id}/edit`} replace variant="primary">
          <FontAwesomeIcon icon="pencil-alt" /> <span className="d-none d-md-inline">Editar</span>
        </Button>
      </Col>
    </Row>
  );
};

export default ProductoSitioSalidaDetail;
