describe('Negative Assertion Test', () => {

    it('Should not display an error before login', () => {

        cy.visit('https://www.saucedemo.com/');

        cy.get('[data-test="error"]')
            .should('not.exist');

    });

});