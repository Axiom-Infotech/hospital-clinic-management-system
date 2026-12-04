import '@testing-library/jest-dom/vitest';
import {vi} from 'vitest';
globalThis.ResizeObserver=class{observe(){}unobserve(){}disconnect(){}};
Element.prototype.scrollIntoView=vi.fn();
window.matchMedia=vi.fn(()=>({matches:false,addListener(){},removeListener(){},addEventListener(){},removeEventListener(){}}));
