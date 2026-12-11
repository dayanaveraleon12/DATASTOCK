import {
  Barcode,
  Boxes,
  ClipboardList,
  History,
  IdCard,
  LayoutDashboard,
  type LucideIcon,
  Package,
  Store,
  Tag,
  Truck,
  UserCog,
  UserRound,
} from 'lucide-react';

import { ADMIN_MENU_SECTIONS } from 'app/entities/menu-admin';
import { Authority } from 'app/shared/jhipster/constants';

export interface INavItem {
  label: string;
  to: string;
  icon: LucideIcon;
  /** Roles que pueden ver el enlace. Sin roles = cualquier usuario con sesión. */
  roles?: Authority[];
  /** Solo para ADMIN cuando la documentación de la API está activada. */
  needsOpenApi?: boolean;
  end?: boolean;
}

export interface INavSection {
  title: string;
  items: INavItem[];
  /** Si es true, los enlaces van dentro de un grupo que se abre y se cierra. */
  collapsible?: boolean;
  icon?: LucideIcon;
}

const { ADMIN, EMPRESARIO, BODEGA, EMPLEADO } = Authority;
const TODOS_LOS_ROLES_DE_NEGOCIO = [EMPRESARIO, BODEGA, EMPLEADO];
const GERENCIA = [EMPRESARIO, BODEGA];

export const NAV_SECTIONS: INavSection[] = [
  {
    title: 'Principal',
    items: [
      { label: 'Dashboard', to: '/dashboard', icon: LayoutDashboard, end: true },
      { label: 'Inventario', to: '/inventario', icon: Package, roles: [ADMIN, ...TODOS_LOS_ROLES_DE_NEGOCIO] },
    ],
  },
  {
    title: 'Solicitudes',
    items: [
      { label: 'Gestión Remisiones', to: '/remision', icon: ClipboardList, roles: TODOS_LOS_ROLES_DE_NEGOCIO },
      { label: 'Traslados', to: '/traslado', icon: Truck, roles: TODOS_LOS_ROLES_DE_NEGOCIO },
    ],
  },
  {
    title: 'Historial',
    items: [{ label: 'Historial', to: '/salida', icon: History, roles: GERENCIA }],
  },
  {
    title: 'Catálogos',
    collapsible: true,
    icon: Boxes,
    items: [
      { label: 'Producto', to: '/producto', icon: Package, roles: TODOS_LOS_ROLES_DE_NEGOCIO },
      { label: 'Categoría', to: '/categoria', icon: Tag, roles: TODOS_LOS_ROLES_DE_NEGOCIO },
      { label: 'Marca', to: '/marca', icon: Tag, roles: TODOS_LOS_ROLES_DE_NEGOCIO },
      { label: 'Presentación', to: '/presentacion', icon: Boxes, roles: TODOS_LOS_ROLES_DE_NEGOCIO },
      { label: 'Lote', to: '/lote', icon: Barcode, roles: TODOS_LOS_ROLES_DE_NEGOCIO },
      { label: 'Producto Sitio', to: '/producto-sitio', icon: Store, roles: TODOS_LOS_ROLES_DE_NEGOCIO },
      { label: 'Estado Producto', to: '/estado-producto', icon: ClipboardList, roles: GERENCIA },
      { label: 'Sitio', to: '/sitio', icon: Store, roles: GERENCIA },
      { label: 'Cuenta', to: '/cuenta', icon: UserRound, roles: [EMPRESARIO] },
      { label: 'Cuenta Sitio', to: '/cuenta-sitio', icon: UserCog, roles: GERENCIA },
      { label: 'Tipo Documento', to: '/tipo-documento', icon: IdCard, roles: [EMPRESARIO] },
      { label: 'Código', to: '/codigo', icon: Barcode, roles: GERENCIA },
      { label: 'Motivo Salida', to: '/motivo-salida', icon: ClipboardList, roles: GERENCIA },
      { label: 'Producto Sitio Salida', to: '/producto-sitio-salida', icon: Package, roles: GERENCIA },
      { label: 'Traslado Producto Sitio', to: '/traslado-producto-sitio', icon: Truck, roles: GERENCIA },
    ],
  },
  ...ADMIN_MENU_SECTIONS,
];

/** Nombre del rol principal para mostrar bajo el nombre del usuario. */
export const roleLabel = (authorities: string[] = []): string => {
  if (authorities.includes(Authority.EMPRESARIO)) return 'Empresario';
  if (authorities.includes(Authority.ADMIN)) return 'Administrador';
  if (authorities.includes(Authority.BODEGA)) return 'Admin de Inventario';
  if (authorities.includes(Authority.EMPLEADO)) return 'Empleado';
  return 'Usuario';
};
