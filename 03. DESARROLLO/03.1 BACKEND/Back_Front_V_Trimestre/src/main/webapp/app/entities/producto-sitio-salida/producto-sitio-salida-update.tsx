import React, { useEffect } from 'react';
import { Button, Col, FormText, Row } from 'react-bootstrap';
import { ValidatedField, ValidatedForm } from 'react-jhipster';
import { Link, useNavigate, useParams } from 'react-router';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';
import { getEntities as getProductoSitios } from 'app/entities/producto-sitio/producto-sitio.reducer';
import { getEntities as getSalidas } from 'app/entities/salida/salida.reducer';

import { createEntity, getEntity, reset, updateEntity } from './producto-sitio-salida.reducer';

export const ProductoSitioSalidaUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const productoSitios = useAppSelector(state => state.productoSitio.entities);
  const salidas = useAppSelector(state => state.salida.entities);
  const productoSitioSalidaEntity = useAppSelector(state => state.productoSitioSalida.entity);
  const loading = useAppSelector(state => state.productoSitioSalida.loading);
  const updating = useAppSelector(state => state.productoSitioSalida.updating);
  const updateSuccess = useAppSelector(state => state.productoSitioSalida.updateSuccess);

  const handleClose = () => {
    navigate(`/producto-sitio-salida${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getProductoSitios({}));
    dispatch(getSalidas({}));
  }, []);

  useEffect(() => {
    if (updateSuccess) {
      handleClose();
    }
  }, [updateSuccess]);

  const saveEntity = values => {
    if (values.id !== undefined && typeof values.id !== 'number') {
      values.id = Number(values.id);
    }

    const entity = {
      ...productoSitioSalidaEntity,
      ...values,
      productoSitio: productoSitios.find(it => it.id.toString() === values.productoSitio?.toString()),
      salida: salidas.find(it => it.id.toString() === values.salida?.toString()),
    };

    if (isNew) {
      dispatch(createEntity(entity));
    } else {
      dispatch(updateEntity(entity));
    }
  };

  const defaultValues = () =>
    isNew
      ? {}
      : {
          ...productoSitioSalidaEntity,
          productoSitio: productoSitioSalidaEntity?.productoSitio?.id,
          salida: productoSitioSalidaEntity?.salida?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="datastockApp.productoSitioSalida.home.createOrEditLabel" data-cy="ProductoSitioSalidaCreateUpdateHeading">
            Crear o editar Producto Sitio Salida
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm mode="all" defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew && (
                <ValidatedField name="id" required readOnly id="producto-sitio-salida-id" label="ID" validate={{ required: true }} />
              )}
              <ValidatedField
                id="producto-sitio-salida-productoSitio"
                name="productoSitio"
                data-cy="productoSitio"
                label="Producto Sitio"
                type="select"
                required
              >
                <option value="" key="0" />
                {productoSitios
                  ? productoSitios.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <ValidatedField id="producto-sitio-salida-salida" name="salida" data-cy="salida" label="Salida" type="select" required>
                <option value="" key="0" />
                {salidas
                  ? salidas.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>Este campo es obligatorio.</FormText>
              <Button
                as={Link as any}
                id="cancel-save"
                data-cy="entityCreateCancelButton"
                to="/producto-sitio-salida"
                replace
                variant="info"
              >
                <FontAwesomeIcon icon="arrow-left" />
                &nbsp;
                <span className="d-none d-md-inline">Volver</span>
              </Button>
              &nbsp;
              <Button variant="primary" id="save-entity" data-cy="entityCreateSaveButton" type="submit" disabled={updating}>
                <FontAwesomeIcon icon="save" />
                &nbsp; Guardar
              </Button>
            </ValidatedForm>
          )}
        </Col>
      </Row>
    </div>
  );
};

export default ProductoSitioSalidaUpdate;
