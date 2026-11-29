<?php

declare(strict_types=1);

namespace App\Tests\Entity;

use App\Entity\Measurement;
use PHPUnit\Framework\Attributes\DataProvider;
use PHPUnit\Framework\TestCase;

class MeasurementTest extends TestCase
{
    private Measurement $measurement;
    protected function setUp(): void
    {
        $this->measurement = new Measurement();
    }

    #[DataProvider('dataGetFahrenheit')]
    public function testGetFahrenheit(float $celsius, float $expectedFahrenheit): void
    {
        $this->measurement->setCelcius($celsius);
        $result = round($this->measurement->getFahrenheit(),2);
        $this->assertSame($expectedFahrenheit, $result);

    }
    public static function dataGetFahrenheit(): array
    {
        return [
            [0,32],
            [-100,-148],
            [100,212],
            [44.2,111.56],
            [-40, -40.0],
            [37, 98.6],
            [-10, 14.0],
            [15, 59.0],
            [25.6, 78.08],
            [-273.2, -459.76],
        ];
    }
}
