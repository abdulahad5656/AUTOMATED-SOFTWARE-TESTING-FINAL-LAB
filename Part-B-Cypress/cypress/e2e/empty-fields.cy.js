describe('Empty Login Fields Test', () => {

    it('Should show validation for empty fields', () => {

        cy.visit('https://www.saucedemo.com/');

        cy.get('#login-button').click();

        cy.get('[data-test="error"]')
            .should('be.visible')
            .and('contain.text', 'Username is required');

    });

});