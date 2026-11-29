<?php

namespace App\Controller;

use App\Entity\Measurement;
use App\Service\WeatherUtil;
use Symfony\Bundle\FrameworkBundle\Controller\AbstractController;
use Symfony\Component\HttpFoundation\JsonResponse;
use Symfony\Component\HttpKernel\Attribute\MapQueryParameter;
use Symfony\Component\Routing\Attribute\Route;
use Symfony\Component\HttpFoundation\Response;

final class WeatherApiController extends AbstractController
{
    public function __construct(
        private readonly WeatherUtil $weatherUtil
    )
    {}
    #[Route('/api/v1/weather', name: 'app_weather_api', methods: ['GET'])]
    public function index(
        #[MapQueryParameter] string $city,
        #[MapQueryParameter] string $country,
        #[MapQueryParameter] bool $json = false,
        #[MapQueryParameter] bool $twig = false,
    ): Response {
        $measurements = $this->weatherUtil->getWeatherForCountryAndCity($country, $city);

        $formattedMeasurements = array_map(
            static fn(Measurement $m): array => [
                'date' => $m->getDate()->format('Y-m-d'),
                'celsius' => $m->getCelcius(),
                'fahrenheit' => $m->getFahrenheit(),
            ],
            $measurements
        );

        $payload = [
            'city' => $city,
            'country' => $country,
            'measurements' => $formattedMeasurements,
        ];

        if ($json) {
            if ($twig) {
                return $this->render(
                    'weather_api/index.json.twig',
                    ['payload' => $payload]
                );
            }

            return $this->json($payload);
        }

        if ($twig) {
            return $this->render(
                'weather_api/index.csv.twig', [
                'payload' => $payload
            ]);
        }

        $csv = "city,country,date,celsius\n";

        $csv .= implode("\n", array_map(fn(Measurement $m) => implode(',', [
            $city,
            $country,
            $m->getDate()->format('Y-m-d'),
            $m->getCelcius(),
            $m->getFahrenheit(),
        ]), $measurements));

        return new Response($csv,  Response::HTTP_OK, [
            'Content-Type' => 'text/plain; charset=UTF-8',
        ]);
    }
}
