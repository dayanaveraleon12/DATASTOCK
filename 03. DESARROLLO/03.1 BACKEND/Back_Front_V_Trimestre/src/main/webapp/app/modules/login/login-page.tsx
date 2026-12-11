import React, { useState } from 'react';
import { Alert, Button, Form } from 'react-bootstrap';
import { type FieldValues, useForm } from 'react-hook-form';
import { Link } from 'react-router';

import { Eye, EyeOff } from 'lucide-react';

import { BrandMark } from 'app/shared/layout/brand-mark';

import { DEMO_ACCESSES } from './demo-accesses';

export interface ILoginPageProps {
  loginError: boolean;
  handleLogin: (username: string, password: string, rememberMe: boolean) => void;
}

const POINTS = ['Bodega central + 4 tiendas', 'Remisiones con trazabilidad', 'Alertas automáticas de stock', 'Roles y permisos granulares'];

const LoginPage = ({ loginError, handleLogin }: ILoginPageProps) => {
  const [showPassword, setShowPassword] = useState(false);
  const {
    handleSubmit,
    register,
    setValue,
    setFocus,
    formState: { errors },
  } = useForm({ mode: 'onTouched' });

  const onSubmit = ({ username, password, rememberMe }: FieldValues) => handleLogin(username, password, !!rememberMe);

  const fillDemoUser = (username: string) => {
    setValue('username', username, { shouldValidate: true });
    setFocus('password');
  };

  return (
    <div className="ds-login" id="login-page">
      <section className="ds-login__brand">
        <div>
          <div className="ds-login__logo">
            <BrandMark size={26} />
            <span>DataStock</span>
          </div>
          <div className="ds-login__pitch">
            <h1>Gestión inteligente de inventario</h1>
            <p>Control centralizado de stock, remisiones, traslados y movimientos con trazabilidad completa.</p>
          </div>
        </div>
        <ul className="ds-login__points">
          {POINTS.map(point => (
            <li key={point}>{point}</li>
          ))}
        </ul>
      </section>

      <section className="ds-login__panel">
        <div className="ds-login__card">
          <h2 id="login-title" data-cy="loginTitle">
            Iniciar sesión
          </h2>
          <p>Ingresa tus credenciales para continuar</p>

          <Form onSubmit={handleSubmit(onSubmit)} noValidate>
            {loginError && (
              <Alert variant="danger" data-cy="loginError">
                <strong>No se pudo iniciar sesión.</strong> Revisa tu correo y tu contraseña e inténtalo de nuevo.
              </Alert>
            )}

            <div className="ds-login__field">
              <Form.Label htmlFor="username">Correo electrónico</Form.Label>
              <Form.Control
                id="username"
                type="text"
                autoComplete="username"
                autoFocus
                placeholder="correo@ejemplo.com"
                data-cy="username"
                isInvalid={!!errors.username}
                {...register('username', { required: 'Escribe tu correo electrónico.' })}
              />
              {errors.username && <Form.Control.Feedback type="invalid">{errors.username.message as string}</Form.Control.Feedback>}
            </div>

            <div className="ds-login__field">
              <Form.Label htmlFor="password">Contraseña</Form.Label>
              <div className="ds-login__password">
                <Form.Control
                  id="password"
                  type={showPassword ? 'text' : 'password'}
                  autoComplete="current-password"
                  placeholder="••••••••"
                  data-cy="password"
                  isInvalid={!!errors.password}
                  {...register('password', { required: 'Escribe tu contraseña.' })}
                />
                <button
                  type="button"
                  aria-label={showPassword ? 'Ocultar contraseña' : 'Mostrar contraseña'}
                  onClick={() => setShowPassword(visible => !visible)}
                >
                  {showPassword ? <EyeOff size={18} /> : <Eye size={18} />}
                </button>
              </div>
              {errors.password && <Form.Control.Feedback type="invalid">{errors.password.message as string}</Form.Control.Feedback>}
            </div>

            <Form.Check id="rememberMe" type="checkbox" label="Mantener la sesión iniciada" className="mb-3" {...register('rememberMe')} />

            <Button type="submit" variant="primary" className="ds-login__submit" data-cy="submit">
              Iniciar Sesión
            </Button>
          </Form>

          <Link to="/account/reset/request" className="ds-login__forgot" data-cy="forgetYourPasswordSelector">
            ¿Olvidaste tu contraseña?
          </Link>

          {DEMO_ACCESSES.length > 0 && (
            <div className="ds-login__demo">
              <h3>Accesos de prueba</h3>
              <div className="ds-login__demo-grid">
                {DEMO_ACCESSES.map(access => (
                  <button key={access.username} type="button" onClick={() => fillDemoUser(access.username)}>
                    {access.label}
                  </button>
                ))}
              </div>
            </div>
          )}
        </div>
      </section>
    </div>
  );
};

export default LoginPage;
