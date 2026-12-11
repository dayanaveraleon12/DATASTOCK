import React from 'react';

import { Package } from 'lucide-react';

/** Logo de DataStock: caja blanca sobre cuadro verde. */
export const BrandMark = ({ size = 22 }: { size?: number }) => (
  <span className="ds-sidebar__logo" aria-hidden="true">
    <Package size={size} strokeWidth={2} />
  </span>
);

export default BrandMark;
