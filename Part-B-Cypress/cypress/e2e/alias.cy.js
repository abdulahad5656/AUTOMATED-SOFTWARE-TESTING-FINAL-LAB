describe('Alias Practice', () => {

    it('Should use an alias for the username field', () => {

        cy.visit('https://www.saucedemo.com/');

        cy.get('#user-name').as('username');

        cy.get('@username').type('standard_user');

        cy.get('@username')
            .should('have.value', 'standard_user');

    });

});