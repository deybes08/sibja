import { Directive, HostListener, ElementRef, Renderer2 } from '@angular/core';

@Directive({
  selector: '[appUppercase]'
})
export class UppercaseDirective {
  constructor(private el: ElementRef, private renderer: Renderer2) {}

  @HostListener('input', ['$event'])
  onInput(event: Event): void {
    const input = event.target as HTMLInputElement;

    // Guarda la posición actual del cursor
    const selectionStart = input.selectionStart;
    const selectionEnd = input.selectionEnd;

    // Actualiza el valor del input usando Renderer2
    this.renderer.setProperty(input, 'value', input.value.toUpperCase());

    // Restaura la posición del cursor
    input.setSelectionRange(selectionStart, selectionEnd);
  }
}