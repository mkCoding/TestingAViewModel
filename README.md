# Description
Create project were you test a View Models using Mockito

# What I Learned
- How to Set Up a project for Coroutine Testing
- How to Set Up a project for Mockito Testing
- How to properly create a mock in Test Class
- Understand the **AAA(Arrange, Act, Assert)** Pattern used when testing


## Set Up Project for Coroutine Testing
> 1. Create this file once under your test folder

```
// MainDispatcherRule.kt
@OptIn(ExperimentalCoroutinesApi::class)
class MainDispatcherRule(
    private val testDispatcher: TestDispatcher = StandardTestDispatcher()
) : TestWatcher() {
    override fun starting(description: Description?) {
        Dispatchers.setMain(testDispatcher)
    }

    override fun finished(description: Description?) {
        Dispatchers.resetMain()
    }
}
 ````

> 2. Add this at the top of your test class
```
@OptIn(ExperimentalCoroutinesApi::class)
class ExampleViewModelTest {

    @get:Rule // Rule annotation
    val mainDispatcherRule = MainDispatcherRule() // MainDispatcherRule
    .....
```


## Set Up Project for Mockito Testing
> Go to your **app/build.gradle(app level)** and add Mockito dependency
```
 //Mockito
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.mockito:mockito-core:5.0.0")
    testImplementation("org.mockito.kotlin:mockito-kotlin:5.0.0")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.3")
```

## How to Create Mock in your test class
> _ViewModel tests typically depend on a repository.
To isolate the ViewModel's behavior, we mock the repository and define its return values before running each test._
```
class MoviesViewModelTest {
   
...

class UserTestViewModel {

    // 1st create data members for repo and viewModel
    private lateinit var repo: UserRepository
    private lateinit var viewModel: UserViewModel

    // create setUp method to initialize values
    @Before
    fun setup(){
        // Mock
        repo = Mockito.mock() // create mock repo here

        // pass that repo into real View Model since we want to test VM in isolation
        viewModel = UserViewModel(repo) 

    }

````


## Understand the **AAA(Arrange, Act, Assert)** Pattern used when testing
> _This pattern is the most common and clean way to structure unit tests — including tests with Mockito._
> - Arrange -> This is where you set up everything the test needs.
> - Act -> This is where you execute the method you want to test.
> - Assert -> This is where you verify the outcome.

```
   @Test
    fun loadName_updateStateFlowWithRepoValue() = runTest {
        // Arrange - Stub the dependency
        // go to Repo and take note of return type of method and return that type
        whenever(repo.getUserName()).thenReturn("John")

        // Act - call method in your viewModel being tested
        viewModel.loadName()

        // Run all queued coroutines and suspend until nothing is left.
        advanceUntilIdle()

        //Assert - Verify stateFlow output
        Assert.assertEquals("John", viewModel.name.value)
    }

```
> Just for reference here is the loadName() in viewModel

```
    fun loadName(){
        viewModelScope.launch {
            val result = repository.getUserName()
            _name.value = result
        }
    }
```













