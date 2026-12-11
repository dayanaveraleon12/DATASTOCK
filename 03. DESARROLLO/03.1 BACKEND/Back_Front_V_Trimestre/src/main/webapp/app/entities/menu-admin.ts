import {
  Barcode,
  BookOpen,
  Boxes,
  ClipboardList,
  Gauge,
  HeartPulse,
  IdCard,
  Package,
  ScrollText,
  Settings,
  Store,
  Tag,
  Truck,
  UserCog,
  UserRound,
  Users,
} from 'lucide-react';

import { Authority } from 'app/shared/jhipster/constants';
import type { INavSection } from 'app/shared/layout/sidebar/nav-config';

/**
 * Menú del rol ADMIN (igual que menu-empresario y menu-empleado, en su propio archivo).
 * Tiene acceso a todas las entidades de entities/routes.tsx, a Usuarios y a las herramientas del sistema.
 */
const { ADMIN } = Authority;

export const ADMIN_MENU_SECTIONS: INavSection[] = [
  {
    title: 'Administración',
    items: [{ label: 'Usuarios', to: '/admin/user-management', icon: Users, roles: [ADMIN] }],
  },
  {
    title: 'Entidades',
    collapsible: true,
    icon: Boxes,
    items: [
      { label: 'Tipo Documento', to: '/tipo-documento', icon: IdCard, roles: [ADMIN] },
      { label: 'Cuenta', to: '/cuenta', icon: UserRound, roles: [ADMIN] },
      { label: 'Categoría', to: '/categoria', icon: Tag, roles: [ADMIN] },
      { label: 'Marca', to: '/marca', icon: Tag, roles: [ADMIN] },
      { label: 'Presentación', to: '/presentacion', icon: Boxes, roles: [ADMIN] },
      { label: 'Estado Producto', to: '/estado-producto', icon: ClipboardList, roles: [ADMIN] },
      { label: 'Producto', to: '/producto', icon: Package, roles: [ADMIN] },
      { label: 'Lote', to: '/lote', icon: Barcode, roles: [ADMIN] },
      { label: 'Producto Sitio', to: '/producto-sitio', icon: Store, roles: [ADMIN] },
      { label: 'Producto Sitio Salida', to: '/producto-sitio-salida', icon: Package, roles: [ADMIN] },
      { label: 'Sitio', to: '/sitio', icon: Store, roles: [ADMIN] },
      { label: 'Cuenta Sitio', to: '/cuenta-sitio', icon: UserCog, roles: [ADMIN] },
      { label: 'Código', to: '/codigo', icon: Barcode, roles: [ADMIN] },
      { label: 'Remisión', to: '/remision', icon: ClipboardList, roles: [ADMIN] },
      { label: 'Traslado', to: '/traslado', icon: Truck, roles: [ADMIN] },
      { label: 'Traslado Producto Sitio', to: '/traslado-producto-sitio', icon: Truck, roles: [ADMIN] },
      { label: 'Motivo Salida', to: '/motivo-salida', icon: ClipboardList, roles: [ADMIN] },
      { label: 'Salida', to: '/salida', icon: ClipboardList, roles: [ADMIN] },
    ],
  },
  {
    title: 'Sistema',
    collapsible: true,
    icon: Settings,
    items: [
      { label: 'Métricas', to: '/admin/metrics', icon: Gauge, roles: [ADMIN] },
      { label: 'Salud', to: '/admin/health', icon: HeartPulse, roles: [ADMIN] },
      { label: 'Configuración', to: '/admin/configuration', icon: Settings, roles: [ADMIN] },
      { label: 'Logs', to: '/admin/logs', icon: ScrollText, roles: [ADMIN] },
      { label: 'API', to: '/admin/docs', icon: BookOpen, roles: [ADMIN], needsOpenApi: true },
    ],
  },
];
