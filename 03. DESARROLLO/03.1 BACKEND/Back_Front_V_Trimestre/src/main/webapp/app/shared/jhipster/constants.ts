export const MESSAGE_ALERT_HEADER_NAME = 'x-datastockapp-alert';
export const MESSAGE_ERROR_HEADER_NAME = 'x-datastockapp-error';
export const MESSAGE_PARAM_HEADER_NAME = 'x-datastockapp-params';

export const AUTHENTICATION_TOKEN_KEY = 'datastock-authenticationToken';

export enum Authority {
  ADMIN = "ROLE_ADMIN",
  USER = "ROLE_USER",
  ANONYMOUS = "ROLE_ANONYMOUS",
  EMPRESARIO = "ROLE_EMPRESARIO",
  EMPLEADO = "ROLE_EMPLEADO",
  BODEGA = "ROLE_ADMIN_BODEGA"
}
