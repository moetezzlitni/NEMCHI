/* NEMCHI: client-side form validation using Bootstrap 5 and HTML constraints. */
(() => {
  'use strict';
  document.querySelectorAll('form.needs-validation').forEach((form) => {
    form.querySelectorAll('input, select, textarea').forEach((field) => {
      if (field.type === 'hidden' || field.disabled) return;
      field.addEventListener('input', () => { field.classList.remove('is-invalid'); });
      field.addEventListener('change', () => { field.classList.remove('is-invalid'); });
    });
    form.addEventListener('submit', (event) => {
      let valid = true;
      form.querySelectorAll('input, select, textarea').forEach((field) => {
        if (field.type === 'hidden' || field.disabled) return;
        const fieldValid = field.checkValidity();
        field.classList.toggle('is-invalid', !fieldValid);
        field.classList.toggle('is-valid', fieldValid && field.value !== '');
        if (!fieldValid) valid = false;
      });
      if (!valid) { event.preventDefault(); event.stopPropagation(); }
      form.classList.add('was-validated');
    });
  });
})();
