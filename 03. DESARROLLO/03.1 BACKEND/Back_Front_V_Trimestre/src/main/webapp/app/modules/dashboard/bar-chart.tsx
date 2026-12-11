import React from 'react';

import { ITopProduct } from './use-dashboard-data';

const COLORS = ['#16a34a', '#3b82f6', '#8b5cf6', '#f59e0b', '#ef4444', '#06b6d4'];

const WIDTH = 640;
const HEIGHT = 300;
const PADDING = { top: 12, right: 12, bottom: 56, left: 44 };

/** Redondea el máximo hacia arriba a un número "bonito" para el eje (80, 160, 240, 320...). */
const niceMax = (value: number) => {
  if (value <= 0) return 10;
  const step = Math.pow(10, Math.floor(Math.log10(value))) / 2;
  return Math.ceil(value / step) * step;
};

const shorten = (name: string) => (name.length > 14 ? `${name.slice(0, 13)}…` : name);

/** Gráfica de barras simple dibujada con SVG (sin librerías extra). */
export const BarChart = ({ items }: { items: ITopProduct[] }) => {
  const max = niceMax(Math.max(...items.map(item => item.units), 0));
  const ticks = [0, 0.25, 0.5, 0.75, 1].map(fraction => Math.round(max * fraction));
  const plotWidth = WIDTH - PADDING.left - PADDING.right;
  const plotHeight = HEIGHT - PADDING.top - PADDING.bottom;
  const slot = plotWidth / items.length;
  const barWidth = Math.min(slot * 0.62, 44);
  const y = (value: number) => PADDING.top + plotHeight - (value / max) * plotHeight;

  return (
    <svg className="ds-chart" viewBox={`0 0 ${WIDTH} ${HEIGHT}`} role="img" aria-label="Gráfica de los productos más surtidos">
      {ticks.map(tick => (
        <g key={tick}>
          <line className="ds-chart__grid" x1={PADDING.left} x2={WIDTH - PADDING.right} y1={y(tick)} y2={y(tick)} />
          <text className="ds-chart__tick" x={PADDING.left - 8} y={y(tick) + 4} textAnchor="end">
            {tick}
          </text>
        </g>
      ))}
      {items.map((item, index) => {
        const x = PADDING.left + slot * index + (slot - barWidth) / 2;
        const top = y(item.units);
        const centerX = x + barWidth / 2;
        return (
          <g key={item.name}>
            <title>{`${item.name}: ${item.units} unidades`}</title>
            <rect x={x} y={top} width={barWidth} height={PADDING.top + plotHeight - top} rx={4} fill={COLORS[index % COLORS.length]} />
            <text
              className="ds-chart__label"
              textAnchor="end"
              transform={`translate(${centerX} ${HEIGHT - PADDING.bottom + 14}) rotate(-35)`}
            >
              {shorten(item.name)}
            </text>
          </g>
        );
      })}
    </svg>
  );
};

export default BarChart;
