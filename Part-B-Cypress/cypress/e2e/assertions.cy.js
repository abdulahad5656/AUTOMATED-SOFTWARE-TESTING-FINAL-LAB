describe('Assertion Practice', () => {

    beforeEach(() => {
        cy.visit('https://www.saucedemo.com/');
    });

    it('Should display the username field', () => {

        cy.get('#user-name')
            .should('be.visible');

    });

    it('Should display the correct website heading', () => {

        cy.get('.login_logo')
            .should('have.text', 'Swag Labs');

    });

    it('Should have the correct password field type', () => {

        cy.get('#password')
            .should('have.attr', 'type', 'password');

    });

});